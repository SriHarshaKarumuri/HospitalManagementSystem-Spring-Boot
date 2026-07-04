package com.virtusa.hms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.virtusa.hms.entity.Patient;

@Repository
public interface PatientRepo extends JpaRepository<Patient, Integer> {

}
