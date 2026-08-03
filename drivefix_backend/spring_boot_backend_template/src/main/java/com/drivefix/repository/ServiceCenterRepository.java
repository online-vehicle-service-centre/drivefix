package com.drivefix.repository;

import com.drivefix.entities.ServiceCenter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ServiceCenterRepository extends JpaRepository<ServiceCenter, Long> {

    List<ServiceCenter> findByApprovedTrue();
    java.util.Optional<ServiceCenter> findByOwnerId(Long ownerId);
}

