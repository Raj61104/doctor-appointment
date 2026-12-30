package com.doctor.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Doctor {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long doctorId;
	
	@Column(nullable = false, length = 50)
	private String name;
	
	@Column(nullable = false, length = 50)
	private String qualification;
	
	@Column(nullable = false, length = 50)
	private Integer experienceYears;
	
	@Column(nullable = false)
	private Double consultationFee;
	
	@Enumerated(EnumType.STRING)
	private DoctorStatus status;
	
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false, unique = true)
	private Long userId;
	
	@ManyToOne
	@JoinColumn(name = "specialization_id", nullable = false)
	private Specialization specialization;
}
