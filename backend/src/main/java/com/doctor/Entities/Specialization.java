package com.doctor.Entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class Specialization {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private long specializationId;
	
	@Column(nullable = false, length = 50)
	private String name;
	
	@Column(length = 200, nullable = false)
	private String description;
}
