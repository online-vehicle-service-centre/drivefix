package com.drivefix.mapper;

import com.drivefix.dto.BookingResponseDTO;
import com.drivefix.entities.JobCard;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BookingMapper {

    public BookingResponseDTO toBookingResponseDTO(JobCard jobCard) {
        BookingResponseDTO dto = BookingResponseDTO.builder()
                .id(jobCard.getId())
                .scheduleDate(jobCard.getScheduleDate())
                .scheduleTime(jobCard.getScheduleTime())
                .status(jobCard.getStatus())
                .totalAmount(jobCard.getTotalAmount())
                .problemDescription(jobCard.getProblemDescription())
                .createdAt(jobCard.getCreatedAt())
                .build();

        if (jobCard.getCustomer() != null) {
            dto.setCustomerId(jobCard.getCustomer().getId());
            dto.setCustomerName(jobCard.getCustomer().getFirstName() + " " + jobCard.getCustomer().getLastName());
        }

        if (jobCard.getVehicle() != null) {
            dto.setVehicleId(jobCard.getVehicle().getId());
            dto.setVehicleNumber(jobCard.getVehicle().getVehicleNumber());
            dto.setVehicleName(jobCard.getVehicle().getBrand() + " " + jobCard.getVehicle().getModel());
        }

        if (jobCard.getService() != null) {
            dto.setServiceId(jobCard.getService().getId());
            dto.setServiceName(jobCard.getService().getServiceName());
        }

        if (jobCard.getRepairShop() != null) {
            dto.setServiceCenterId(jobCard.getRepairShop().getId());
            dto.setShopName(jobCard.getRepairShop().getShopName());
        }

        return dto;
    }
}

