package com.drivefix.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.drivefix.entities.ServiceCenter;

@Repository
public interface ServiceCenterRepository extends JpaRepository<ServiceCenter, Long> {
	

	List<ServiceCenter> findByApprovedTrue();
	java.util.Optional<ServiceCenter> findByOwnerId(Long ownerId);
	
}
