package com.service.impl;


import java.util.Optional;

import org.springframework.stereotype.Service;

import com.dto.request.PatientRequestDto;
import com.dto.response.PatientResponseDto;
import com.entity.Patient;
import com.exception.PatientAlreadyExistsException;
import com.exception.PatientNotFoundException;
import com.mapper.PatientMapper;
import com.repository.PatientRepository;
import com.service.PatientService;

@Service
public class PatientServiceImpl  implements PatientService {
	
	private final PatientRepository paitentRepository;
	
	private final PatientMapper patientMapper;
	
     
	public PatientServiceImpl(PatientRepository paitentRepository, PatientMapper patientMapper) {
		super();
		this.paitentRepository = paitentRepository;
		this.patientMapper = patientMapper;
	}


	@Override
	public PatientResponseDto registerPatient(PatientRequestDto patientRequestDto) {
		Optional<Patient> existingPatient = paitentRepository.findByEmail(patientRequestDto.getEmail());
		if(existingPatient.isPresent()) {
			throw new PatientAlreadyExistsException("Email " + patientRequestDto.getEmail() + " is AlreadyExists");
		}
		Patient entity = patientMapper.toEntity(patientRequestDto);
		Patient savedPatient = paitentRepository.save(entity);
		return  patientMapper.toResponseDto(savedPatient);
	}


	@Override
	public PatientResponseDto getById(Long id) {
		Optional<Patient> ById = paitentRepository.findById(id);
		if(ById.isEmpty()) {
			throw new PatientNotFoundException("Patient is Not Found");
		}
		Patient patient = ById.get();
		PatientResponseDto responseDto = patientMapper.toResponseDto(patient);
		return responseDto;
	}
	
	

}
