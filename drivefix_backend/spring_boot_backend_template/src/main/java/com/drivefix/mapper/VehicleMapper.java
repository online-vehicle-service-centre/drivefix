package com.drivefix.mapper;

import com.drivefix.dto.VehicleDTO;
import com.drivefix.entities.Vehicle;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class VehicleMapper {

    private final ModelMapper modelMapper;

    public Vehicle toEntity(VehicleDTO dto) {
        return modelMapper.map(dto, Vehicle.class);
    }

    public VehicleDTO toDTO(Vehicle vehicle) {
        VehicleDTO dto = modelMapper.map(vehicle, VehicleDTO.class);
        if (vehicle.getCustomer() != null) {
            dto.setCustomerId(vehicle.getCustomer().getId());
        }
        return dto;
    }
}

