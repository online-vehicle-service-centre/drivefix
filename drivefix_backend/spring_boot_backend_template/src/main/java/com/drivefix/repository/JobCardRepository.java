package com.drivefix.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.drivefix.entities.JobCard;

@Repository
public interface JobCardRepository extends JpaRepository<JobCard, Long> {
    List<JobCard> findByCustomerId(Long customerId);
    boolean existsByServiceId(Long serviceId);
}
