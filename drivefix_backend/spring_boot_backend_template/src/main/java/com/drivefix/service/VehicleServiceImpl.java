package com.drivefix.service;

import com.drivefix.dto.VehicleDTO;
import com.drivefix.entities.User;
import com.drivefix.entities.Vehicle;
import com.drivefix.exception.ResourceNotFoundException;
import com.drivefix.exception.UserAlreadyExistsException;
import com.drivefix.mapper.VehicleMapper;
import com.drivefix.repository.UserRepository;
import com.drivefix.repository.VehicleRepository;
import lombok.RequiredArgsConstructor;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
@RequiredArgsConstructor
public class VehicleServiceImpl implements VehicleService {

    private final VehicleRepository vehicleRepository;
    private final UserRepository userRepository;
    private final VehicleMapper vehicleMapper;

    @Override
    public VehicleDTO addVehicle(Long userId, VehicleDTO dto) {
        User customer = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + userId));

        if (vehicleRepository.existsByVehicleNumber(dto.getVehicleNumber())) {
            throw new UserAlreadyExistsException("Vehicle number already registered: " + dto.getVehicleNumber());
        }

        Vehicle vehicle = vehicleMapper.toEntity(dto);
        vehicle.setCustomer(customer);

        Vehicle savedVehicle = vehicleRepository.save(vehicle);
        return vehicleMapper.toDTO(savedVehicle);
    }

    @Override
    @Transactional(readOnly = true)
    public List<VehicleDTO> getVehiclesByUserId(Long userId) {
        return vehicleRepository.findByCustomerId(userId)
                .stream()
                .map(vehicleMapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public VehicleDTO getVehicleById(Long vehicleId) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + vehicleId));
        return vehicleMapper.toDTO(vehicle);
    }

    @Override
    public VehicleDTO updateVehicle(Long vehicleId, VehicleDTO dto) {
        Vehicle vehicle = vehicleRepository.findById(vehicleId)
                .orElseThrow(() -> new ResourceNotFoundException("Vehicle not found with id: " + vehicleId));

        if (dto.getBrand() != null) vehicle.setBrand(dto.getBrand());
        if (dto.getModel() != null) vehicle.setModel(dto.getModel());
        if (dto.getFuelType() != null) vehicle.setFuelType(dto.getFuelType());
        if (dto.getManufactureYear() != null) vehicle.setManufactureYear(dto.getManufactureYear());
        if (dto.getColor() != null) vehicle.setColor(dto.getColor());
        if (dto.getVehicleNumber() != null) vehicle.setVehicleNumber(dto.getVehicleNumber());

        Vehicle updatedVehicle = vehicleRepository.save(vehicle);
        return vehicleMapper.toDTO(updatedVehicle);
    }

    @Override
    public void deleteVehicle(Long vehicleId) {

        if (vehicleRepository.findById(vehicleId).isEmpty()) {
            throw new ResourceNotFoundException("Vehicle not found with id: " + vehicleId);
        }

        try {
            vehicleRepository.deleteById(vehicleId);
        } catch (DataIntegrityViolationException ex) {
            throw new IllegalStateException(
                    "Cannot delete vehicle because it is associated with one or more job cards. Please delete the related job card(s) first.");
        }
    }
}

