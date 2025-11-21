package com.sistema_matricula.enrollment.util;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.enrollment.domain.model.Enrollment;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentCreateDto;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentResponseDto;
import com.sistema_matricula.student.domain.model.Student;

import java.time.LocalDateTime;

public class EnrollmentCreator {

    public static Enrollment createEnrollmentToBeSaved(Student student, Course course) {
        return Enrollment.builder()
                .student(student)
                .course(course)
                .enrollmentDate(LocalDateTime.now())
                .build();
    }

    public static EnrollmentResponseDto createValidEnrollmentResponseDto() {
        return EnrollmentResponseDto.builder()
                .id(1L)
                .studentId(1L)
                .courseId(1L)
                .enrollmentDate(LocalDateTime.now())
                .build();
    }

    public static EnrollmentCreateDto createEnrollmentCreateDto() {
        return EnrollmentCreateDto.builder()
                .studentId(1L)
                .courseId(1L)
                .build();
    }
}
