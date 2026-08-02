package com.drivefix.controller;

import com.drivefix.dto.ApiResponse;
import com.drivefix.dto.VehicleDTO;
import com.drivefix.entities.User;
import com.drivefix.exception.ResourceNotFoundException;
import com.drivefix.repository.UserRepository;
import com.drivefix.service.VehicleService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class VehicleController {

    private final VehicleService vehicleService;
    private final UserRepository userRepository;

    // ==========================================
    // ADD VEHICLE
    // ==========================================

    @PostMapping("/users/{userId}/vehicles")
    public ResponseEntity<ApiResponse<VehicleDTO>> addVehicle(
            @PathVariable Long userId,
            @Valid @RequestBody VehicleDTO dto) {

        VehicleDTO createdVehicle = vehicleService.addVehicle(userId, dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Vehicle added successfully", createdVehicle));
    }

    @PostMapping("/customer/vehicles")
    public ResponseEntity<ApiResponse<VehicleDTO>> addCustomerVehicle(
            @Valid @RequestBody VehicleDTO dto) {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        VehicleDTO createdVehicle = vehicleService.addVehicle(user.getId(), dto);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Vehicle added successfully", createdVehicle));
    }

    // ==========================================
    // GET USER VEHICLES
    // ==========================================

    @GetMapping("/users/{userId}/vehicles")
    public ResponseEntity<ApiResponse<List<VehicleDTO>>> getVehiclesByUserId(
            @PathVariable Long userId) {

        List<VehicleDTO> vehicles = vehicleService.getVehiclesByUserId(userId);

        return ResponseEntity.ok(
                ApiResponse.success("Vehicles retrieved successfully", vehicles));
    }

    @GetMapping("/customer/vehicles")
    public ResponseEntity<ApiResponse<List<VehicleDTO>>> getCustomerVehicles() {

        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

        String email = authentication.getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<VehicleDTO> vehicles =
                vehicleService.getVehiclesByUserId(user.getId());

        return ResponseEntity.ok(
                ApiResponse.success("Vehicles retrieved successfully", vehicles));
    }

    // ==========================================
    // GET VEHICLE BY ID
    // ==========================================

    @GetMapping({"/vehicles/{vehicleId}", "/customer/vehicles/{vehicleId}"})
    public ResponseEntity<ApiResponse<VehicleDTO>> getVehicleById(
            @PathVariable Long vehicleId) {

        VehicleDTO vehicle = vehicleService.getVehicleById(vehicleId);

        return ResponseEntity.ok(
                ApiResponse.success("Vehicle details retrieved successfully", vehicle));
    }

    // ==========================================
    // UPDATE VEHICLE
    // ==========================================

    @PutMapping({"/vehicles/{vehicleId}", "/customer/vehicles/{vehicleId}"})
    public ResponseEntity<ApiResponse<VehicleDTO>> updateVehicle(
            @PathVariable Long vehicleId,
            @Valid @RequestBody VehicleDTO dto) {

        VehicleDTO updatedVehicle =
                vehicleService.updateVehicle(vehicleId, dto);

        return ResponseEntity.ok(
                ApiResponse.success("Vehicle updated successfully", updatedVehicle));
    }

    // ==========================================
    // DELETE VEHICLE
    // ==========================================

    @DeleteMapping({"/vehicles/{vehicleId}", "/customer/vehicles/{vehicleId}"})
    public ResponseEntity<ApiResponse<String>> deleteVehicle(
            @PathVariable Long vehicleId) {

        vehicleService.deleteVehicle(vehicleId);

        return ResponseEntity.ok(
                ApiResponse.success("Vehicle deleted successfully"));
    }
}