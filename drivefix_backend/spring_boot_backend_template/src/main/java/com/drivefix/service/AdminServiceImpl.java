package com.drivefix.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.drivefix.dto.AdminDashboardDTO;
import com.drivefix.dto.AdminServiceDTO;
import com.drivefix.dto.AdminShopDTO;
import com.drivefix.dto.UserResponseDTO;
import com.drivefix.entities.ServiceCenter;
import com.drivefix.entities.Services;
import com.drivefix.exception.ResourceInUseException;
import com.drivefix.exception.ResourceNotFoundException;
import com.drivefix.mapper.UserMapper;
import com.drivefix.repository.JobCardRepository;
import com.drivefix.repository.ServiceCenterRepository;
import com.drivefix.repository.ServicesRepository;
import com.drivefix.repository.UserRepository;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@Transactional
@RequiredArgsConstructor
public class AdminServiceImpl implements AdminService {
	
	
	private final UserRepository userRepository;
	private final ServiceCenterRepository serviceCenterRepository;
	private final ServicesRepository servicesRepository;
	private final JobCardRepository jobCardRepository;
	
	
	private final UserMapper userMapper;
	
	
	@Override
    @Transactional(readOnly = true)
    public AdminDashboardDTO getDashboardStats() {
        return AdminDashboardDTO.builder()
                .totalCustomers(userRepository.count())
                .totalShops(serviceCenterRepository.count())
                .totalServices(servicesRepository.count())
                .totalBookings(jobCardRepository.count())
                .build();
    }
	
	@Override
    @Transactional(readOnly = true)
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toUserResponseDTO)
                .collect(Collectors.toList());
    }

	
	
	@Override
    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
	
	
	@Override
    @Transactional(readOnly = true)
    public List<AdminShopDTO> getAllShops() {
        return serviceCenterRepository.findAll().stream()
                .map(shop -> AdminShopDTO.builder()
                        .id(shop.getId())
                        .shopName(shop.getShopName())
                        .ownerName(shop.getOwner() != null ? shop.getOwner().getFirstName() + " " + shop.getOwner().getLastName() : "N/A")
                        .email(shop.getEmail())
                        .phone(shop.getPhone())
                        .city(shop.getCity())
                        .state(shop.getState())
                        .approved(shop.getApproved())
                        .rating(shop.getRating())
                        .build())
                .collect(Collectors.toList());
    }
	
	
	@Override
    public void approveShop(Long id) {
        ServiceCenter shop = serviceCenterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shop not found with id: " + id));
        shop.setApproved(true);
        serviceCenterRepository.save(shop);
    }

	@Override
	@Transactional(readOnly = true)
	public List<AdminServiceDTO> getAllServices() {
		return servicesRepository.findAll().stream()
				.map(service -> AdminServiceDTO.builder()
						.id(service.getId())
						.serviceName(service.getServiceName())
						.category(service.getCategory())
						.price(service.getPrice())
						.active(service.getActive())
						.serviceCenterId(service.getServiceCenter() != null ? service.getServiceCenter().getId() : null)
						.serviceCenterName(service.getServiceCenter() != null ? service.getServiceCenter().getShopName() : null)
						.build())
				.collect(Collectors.toList());
	}

	@Override
	public AdminServiceDTO createService(AdminServiceDTO dto) {
		ServiceCenter serviceCenter = serviceCenterRepository.findById(dto.getServiceCenterId())
				.orElseThrow(() -> new ResourceNotFoundException("ServiceCenter not found with id: " + dto.getServiceCenterId()));

		Services service = Services.builder()
				.serviceName(dto.getServiceName())
				.category(dto.getCategory())
				.price(dto.getPrice())
				.active(dto.getActive() != null ? dto.getActive() : true)
				.serviceCenter(serviceCenter)
				.build();

		Services savedService = servicesRepository.save(service);

		return AdminServiceDTO.builder()
				.id(savedService.getId())
				.serviceName(savedService.getServiceName())
				.category(savedService.getCategory())
				.price(savedService.getPrice())
				.active(savedService.getActive())
				.serviceCenterId(savedService.getServiceCenter().getId())
				.serviceCenterName(savedService.getServiceCenter().getShopName())
				.build();
	}
	
	
	
	@Override
    public void deleteService(Long id) {
        Services service = servicesRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Service not found with id: " + id));

        if (jobCardRepository.existsByServiceId(id)) {
            throw new ResourceInUseException("Cannot delete service because it is used in existing job cards.");
        }

        servicesRepository.delete(service);
    }
	

}
