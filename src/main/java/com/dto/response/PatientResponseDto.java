package com.dto.response;

import java.time.LocalDate;


import com.enums.BloodGroup;
import com.enums.Gender;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class PatientResponseDto {

	private Long patientId;
	
	private String firstName;
	
	private String lastName;
	
	private LocalDate dateOfBirth;
	
	private Gender gender;
	
	private String phoneNumber;
	
	private String email;
	
	private String address;
	
	private BloodGroup bloodGroup;
	
	
}
