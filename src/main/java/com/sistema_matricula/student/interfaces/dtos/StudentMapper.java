package com.sistema_matricula.student.interfaces.dtos;

import com.sistema_matricula.student.domain.model.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    Student toEntity(StudentCreateDto dto);

    StudentResponseDto toResponseDto(Student entity);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromUpdateDto(StudentUpdateDto dto, @MappingTarget Student entity);
}
