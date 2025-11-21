package com.sistema_matricula.course.interfaces.dtos;

import com.sistema_matricula.course.domain.model.Status;
import com.sistema_matricula.student.interfaces.dtos.StudentResponseDto;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.hateoas.RepresentationModel;

@EqualsAndHashCode(callSuper = true)
@Data
@AllArgsConstructor
@Builder
public class CourseResponseDto extends RepresentationModel<StudentResponseDto> {
    private Long id;
    private String name;
    private String description;
    private Status status;
}