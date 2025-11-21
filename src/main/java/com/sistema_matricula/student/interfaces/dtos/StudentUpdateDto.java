package com.sistema_matricula.student.interfaces.dtos;

import com.sistema_matricula.student.domain.model.Status;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class StudentUpdateDto {
    @NotBlank
    private String name;

    @Size(max = 120)
    private String email;

    @NotNull
    private Status status;
}
