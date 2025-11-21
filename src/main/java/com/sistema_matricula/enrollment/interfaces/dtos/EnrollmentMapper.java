package com.sistema_matricula.enrollment.interfaces.dtos;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.enrollment.domain.model.Enrollment;
import com.sistema_matricula.student.domain.model.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EnrollmentMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "student", source = "student")
    @Mapping(target = "course", source = "course")
    @Mapping(target = "enrollmentDate", ignore = true)
    Enrollment toEntity(Student student, Course course);

    @Mapping(target = "studentId", source = "student.id")
    @Mapping(target = "courseId", source = "course.id")
    EnrollmentResponseDto toResponseDto(Enrollment enrollment);
}
