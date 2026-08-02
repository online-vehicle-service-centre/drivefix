package com.drivefix.service;

import com.drivefix.dto.VehicleDTO;

import java.util.List;

public interface VehicleService {

    VehicleDTO addVehicle(Long userId, VehicleDTO dto);

    List<VehicleDTO> getVehiclesByUserId(Long userId);

    VehicleDTO getVehicleById(Long vehicleId);

    VehicleDTO updateVehicle(Long vehicleId, VehicleDTO dto);

    void deleteVehicle(Long vehicleId);
}

