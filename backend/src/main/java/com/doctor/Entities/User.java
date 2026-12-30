package com.doctor.Entities;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor

public class User {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long userId;
	
	@Column(length = 50, nullable = false)
	private String name;
	
	@Column(length = 30, nullable = false, unique = true)
	private String email;
	
	@Column(length = 50, nullable = false)
	private String passwordHash;
	
	@Column(length = 13, nullable = false, unique = true)
	private String phoneNo;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Role role;
	
	@Column(name = "Created_At", nullable = false)
	private LocalDateTime createdAt;
	
	@PrePersist
	public void onCreate() {
	    this.createdAt = LocalDateTime.now();
	}
}
