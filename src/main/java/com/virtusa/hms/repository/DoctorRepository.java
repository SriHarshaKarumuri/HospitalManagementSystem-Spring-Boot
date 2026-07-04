package com.virtusa.hms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.virtusa.hms.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Integer> {

	Doctor findByDocname(String username);

	}
