package com.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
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
@ToString
@Entity
@Builder
@Table(name="prescriptions")
public class Prescription {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long prescriptionId;
	
	@Column(nullable = false,length = 250)
	private String diagnosis;
	
	@Column(nullable = false,columnDefinition = "TEXT")
	private String  medicines;
	
	@Column(columnDefinition = "TEXT")
	private String notes;
	
	@OneToOne( fetch = FetchType.LAZY)
	@JoinColumn(name = "appointment_id",nullable = false,unique = true)
	@ToString.Exclude
	private Appointment appointment;

}
