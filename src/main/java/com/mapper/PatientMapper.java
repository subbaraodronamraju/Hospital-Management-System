package com.mapper;

import org.springframework.stereotype.Component;

import com.dto.request.PatientRequestDto;
import com.dto.response.PatientResponseDto;
import com.entity.Patient;


@Component
public class PatientMapper {

	public Patient toEntity(PatientRequestDto patientRequestDto) {
	 return 	Patient.builder()
		       .firstName(patientRequestDto.getFirstName())
		       .lastName(patientRequestDto.getLastName())
		       .dateOfBirth(patientRequestDto.getDateOfBirth())
		       .gender(patientRequestDto.getGender())
		       .phoneNumber(patientRequestDto.getPhoneNumber())
		       .email(patientRequestDto.getEmail())
		       .address(patientRequestDto.getAddress())
		       .bloodGroup(patientRequestDto.getBloodGroup())
		       .build();
		     
	}
	
	public PatientResponseDto toResponseDto(Patient patient) {
		return PatientResponseDto.builder()
				                 .patientId(patient.getPatientId())
				                 .firstName(patient.getFirstName())
				                 .lastName(patient.getLastName())
				                 .dateOfBirth(patient.getDateOfBirth())
				                 .gender(patient.getGender())
				                 .phoneNumber(patient.getPhoneNumber())
				                 .email(patient.getEmail())
				                 .address(patient.getAddress())
				                 .bloodGroup(patient.getBloodGroup())
				                 .build();
				                		 
	}
	
}
