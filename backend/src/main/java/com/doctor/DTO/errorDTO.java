package com.doctor.DTO;

import java.time.LocalDateTime;

public record errorDTO(
		String error,
		LocalDateTime time
){}
