package com.drivefix.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.drivefix.entities.JobCard;

@Repository
public interface JobCardRepository extends JpaRepository<JobCard, Long> {

}
