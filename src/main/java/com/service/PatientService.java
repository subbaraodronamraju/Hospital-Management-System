package com.service;

import org.springframework.stereotype.Service;

import com.dto.request.PatientRequestDto;
import com.dto.response.PatientResponseDto;

@Service
public interface PatientService {
  
	public PatientResponseDto registerPatient(PatientRequestDto patientRequestDto);
}
