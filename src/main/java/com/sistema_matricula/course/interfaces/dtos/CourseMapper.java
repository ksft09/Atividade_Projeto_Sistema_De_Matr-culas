package com.sistema_matricula.course.interfaces.dtos;


import com.sistema_matricula.course.domain.model.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    Course toEntity(CourseCreateDto dto);

    CourseResponseDto toResponseDto(Course entity);

    @Mapping(target = "id", ignore = true)
    void updateEntityFromUpdateDto(CourseUpdateDto dto, @MappingTarget Course entity);
}
