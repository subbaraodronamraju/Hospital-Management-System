package com.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.entity.*;

@Repository
public interface PatientRepository extends JpaRepository< Patient, Long> {
    
	
	public Optional<Patient> findByEmail(String email);
	
}
