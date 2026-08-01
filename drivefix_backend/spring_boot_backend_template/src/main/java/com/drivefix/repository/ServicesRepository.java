package com.drivefix.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.drivefix.entities.Services;

import org.springframework.transaction.annotation.Transactional;

@Repository
public interface ServicesRepository extends JpaRepository<Services,Long> {

	List<Services> findByServiceCenterId(Long serviceCenterId);
	
	List<Services> findByActiveTrue();
	
	
	
	
}
