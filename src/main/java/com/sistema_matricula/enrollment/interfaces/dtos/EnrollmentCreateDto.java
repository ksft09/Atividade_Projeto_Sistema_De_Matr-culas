package com.sistema_matricula.enrollment.interfaces.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class EnrollmentCreateDto {

    @NotNull
    private Long studentId;

    @NotNull
    private Long courseId;
}