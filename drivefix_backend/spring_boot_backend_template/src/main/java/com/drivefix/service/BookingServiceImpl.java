package com.drivefix.service;

import com.drivefix.dto.BookingRequestDTO;
import com.drivefix.dto.BookingResponseDTO;
import com.drivefix.entities.JobCard;
import com.drivefix.entities.ServiceCenter;
import com.drivefix.entities.Services;
import com.drivefix.entities.User;
import com.drivefix.entities.Vehicle;
import com.drivefix.enums.BookingStatus;
import com.drivefix.enums.Role;
import com.drivefix.exception.ResourceNotFoundException;
import com.drivefix.mapper.BookingMapper;
import com.drivefix.repository.JobCardRepository;
//import com.drivefix.repository.ServiceCenterRepository;
import com.drivefix.repository.ServicesRepository;
import com.drivefix.repository.UserRepository;
import com.drivefix.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;


@Service
@Transactional
@RequiredArgsConstructor
public class BookingServiceImpl implements BookingService {
	private final JobCardRepository jobCardRepository;
    private final UserRepository userRepository;
    private final VehicleRepository vehicleRepository;
    private final ServicesRepository servicesRepository;
//    private final ServiceCenterRepository serviceCenterRepository;
    private final BookingMapper bookingMapper;

    @Override
    public BookingResponseDTO createBooking(Long userId, BookingRequestDTO dto) {
        User customer = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + userId));

        if (customer.getRole() != Role.ROLE_CUSTOMER) {
            throw new ResourceNotFoundException("User with id: " + userId + " is not a customer");
        }

        if (dto.getScheduleDate() != null && dto.getScheduleDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Schedule date cannot be in the past");
        }

        Vehicle vehicle = vehicleRepository.findById(dto.getVehicleId())
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + dto.getVehicleId()));

        if (vehicle.getCustomer() == null || !vehicle.getCustomer().getId().equals(customer.getId())) {
            throw new IllegalArgumentException("Vehicle with id: " + dto.getVehicleId() + " does not belong to customer id: " + userId);
        }

        Services service = servicesRepository.findById(dto.getServiceId())
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + dto.getServiceId()));

//        ServiceCenter repairShop = serviceCenterRepository.findById(dto.getServiceCenterId())
//                .orElseThrow(() -> new ResourceNotFoundException("Service Center not found with id: " + dto.getServiceCenterId()));

        JobCard jobCard = JobCard.builder()
                .scheduleDate(dto.getScheduleDate())
                .scheduleTime(dto.getScheduleTime())
                .status(BookingStatus.PENDING)
                .totalAmount(service.getPrice())
                .problemDescription(dto.getProblemDescription())
                .createdAt(LocalDateTime.now())
                .customer(customer)
                .vehicle(vehicle)
                .service(service)
//                .repairShop(repairShop)
                .build();

        JobCard savedJobCard = jobCardRepository.save(jobCard);
        return bookingMapper.toBookingResponseDTO(savedJobCard);
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<BookingResponseDTO> getBookingsByUserId(Long userId) {
        User customer = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + userId));

        if (customer.getRole() != Role.ROLE_CUSTOMER) {
            throw new ResourceNotFoundException("User with id: " + userId + " is not a customer");
        }

        return jobCardRepository.findByCustomerId(userId)
                .stream()
                .map(bookingMapper::toBookingResponseDTO)
                .collect(Collectors.toList());
    }
    
    @Override
    @Transactional(readOnly = true)
    public BookingResponseDTO getBookingById(Long bookingId) {
        JobCard jobCard = jobCardRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking/JobCard not found with id: " + bookingId));
        return bookingMapper.toBookingResponseDTO(jobCard);
    }
    
    @Override
    public void cancelBooking(Long bookingId) {
        JobCard jobCard = jobCardRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking/JobCard not found with id: " + bookingId));

        if (jobCard.getStatus() == BookingStatus.CANCELLED) {
            throw new IllegalStateException("Booking with id: " + bookingId + " is already cancelled");
        }

        if (jobCard.getStatus() == BookingStatus.IN_PROGRESS ||
            jobCard.getStatus() == BookingStatus.COMPLETED ||
            jobCard.getStatus() == BookingStatus.DELIVERED) {
            throw new IllegalStateException("Cannot cancel booking with current status: " + jobCard.getStatus());
        }

        if (jobCard.getStatus() == BookingStatus.REJECTED) {
            throw new IllegalStateException("Cannot cancel a booking that was already rejected by the repair shop");
        }

        jobCard.setStatus(BookingStatus.CANCELLED);
        jobCardRepository.save(jobCard);
    }
}
