package com.entity;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.enums.BloodGroup;
import com.enums.Gender;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;


@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="patients")
@Builder
public class Patient {
	
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long patientId;
	
	@Column(nullable = false,length = 100)
	private String firstName;
	
	@Column(nullable = false,length = 100)
	private String lastName;
	
	@Column(nullable = false)
	private LocalDate dateOfBirth;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Gender gender;
	
	@Column(nullable = false,length = 10)
	private String phoneNumber;
	
	@Column(nullable = false,unique = true,length = 150)
	private String email;
	
	@Column(nullable = false,length = 100)
	private String address;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false,length = 50)
	private BloodGroup bloodGroup;
	
	@OneToMany(mappedBy = "patient",cascade = CascadeType.ALL,fetch = FetchType.LAZY)
	@Builder.Default
	@ToString.Exclude
	private List<Appointment> appointments= new ArrayList<>();
	
	

	

}
