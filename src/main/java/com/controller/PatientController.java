package com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.dto.request.PatientRequestDto;
import com.dto.response.PatientResponseDto;
import com.service.PatientService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/patients")
public class PatientController {
   
	private final PatientService patientService;

	public PatientController(PatientService patientService) {
		this.patientService = patientService;
	}
	
	@PostMapping
	public PatientResponseDto registerPatient(@Valid @RequestBody PatientRequestDto requestDTO) {
		return  patientService.registerPatient(requestDTO);
	}
	
	@GetMapping("/{id}")
	public PatientResponseDto getPatientById(@PathVariable Long id) {
		return patientService.getById(id);
	}
}
