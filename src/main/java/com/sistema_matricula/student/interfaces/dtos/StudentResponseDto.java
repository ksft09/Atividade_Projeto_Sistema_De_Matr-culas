package com.sistema_matricula.student.interfaces.dtos;


import com.sistema_matricula.student.domain.model.Status;
import lombok.*;
import org.springframework.hateoas.RepresentationModel;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@Builder
public class StudentResponseDto extends RepresentationModel<StudentResponseDto> {
    private Long id;
    private String name;
    private String email;
    private Status status;
}
