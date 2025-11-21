package com.sistema_matricula.student.interfaces.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class StudentCreateDto {

    @NotBlank
    private String name;

    @Size(max = 120)
    @Email
    private String email;
}
