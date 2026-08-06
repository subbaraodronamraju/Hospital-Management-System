package com.dto.request;

import java.time.LocalDate;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;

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
public class PatientRequestDto {

	@NotBlank(message="This Field Should be Filled")
	private String firstName;
	
	@NotBlank(message="This Field Should be Filled")
	private String lastName;

	@NotNull(message="Date should be not Null")
	@Past(message="DateofBirth should be past")
	private LocalDate dateOfBirth;
	
	@NotNull(message="Gender is required")
	private Gender gender;
	
	@NotBlank(message = "Phone number is required")
	@Pattern(
	    regexp = "^[0-9]{10}$",
	    message = "Phone number must contain exactly 10 digits"
	)
	private String phoneNumber;
	
	@NotBlank(message = "Email is required")
	@Email(message = "Enter a valid email")
	private String email;
	
	@NotBlank(message="This Field Should be Filled")
	private String address;
	
	@NotNull(message = "Blood group is required")
	private BloodGroup bloodGroup;
	
	
}
