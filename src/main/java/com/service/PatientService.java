package com.service;


import com.dto.request.PatientRequestDto;
import com.dto.response.PatientResponseDto;

public interface PatientService {
  
	public PatientResponseDto registerPatient(PatientRequestDto patientRequestDto);
	
	public PatientResponseDto getById(Long id);
}
