package com.drivefix.repository;

import com.drivefix.entities.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    // Check duplicate vehicle number
    boolean existsByVehicleNumber(String vehicleNumber);

    // Get all vehicles of a customer
    List<Vehicle> findByCustomerId(Long customerId);
}