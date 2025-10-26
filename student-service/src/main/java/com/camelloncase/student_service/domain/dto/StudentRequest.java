package com.camelloncase.student_service.domain.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record StudentRequest(
		@NotBlank String name,
		@NotNull int age,
		@NotBlank String gender,
		@NotNull int schoolId
) {}
