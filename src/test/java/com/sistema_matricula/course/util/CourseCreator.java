package com.sistema_matricula.course.util;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.course.domain.model.Status;
import com.sistema_matricula.course.interfaces.dtos.CourseCreateDto;
import com.sistema_matricula.course.interfaces.dtos.CourseResponseDto;
import com.sistema_matricula.course.interfaces.dtos.CourseUpdateDto;

public class CourseCreator {

    public static Course createCourseToBeSaved() {
        return Course.builder()
                .name("Java Spring Boot")
                .description("Complete Spring Boot course")
                .status(Status.OPEN)
                .build();
    }

    public static CourseCreateDto createCourseCreateDtoToBeSaved() {
        return CourseCreateDto.builder()
                .name("Java Spring Boot")
                .description("Complete Spring Boot course")
                .status(Status.OPEN)
                .build();
    }

    public static CourseUpdateDto createCourseUpdateDtoToBeSaved() {
        return CourseUpdateDto.builder()
                .name("Advanced Spring Boot")
                .description("Deep dive into Spring Boot")
                .status(Status.IN_PROGRESS)
                .build();
    }

    public static Course createValidCourse() {
        return Course.builder()
                .id(1L)
                .name("Java Spring Boot")
                .description("Complete Spring Boot course")
                .status(Status.OPEN)
                .build();
    }

    public static CourseResponseDto createValidCourseResponseDto() {
        Course course = createValidCourse();
        return CourseResponseDto.builder()
                .id(course.getId())
                .name(course.getName())
                .description(course.getDescription())
                .status(course.getStatus())
                .build();
    }

    public static CourseResponseDto createValidUpdatedCourseResponseDto() {
        return CourseResponseDto.builder()
                .id(1L)
                .name("Advanced Spring Boot")
                .description("Deep dive into Spring Boot")
                .status(Status.IN_PROGRESS)
                .build();
    }

    public static Course createValidUpdatedCourse() {
        return Course.builder()
                .id(1L)
                .name("Advanced Spring Boot")
                .description("Deep dive into Spring Boot")
                .status(Status.IN_PROGRESS)
                .build();
    }

    public static Course createCourseWithId(Long id) {
        Course course = createValidCourse();
        return Course.builder()
                .id(id)
                .name(course.getName())
                .description(course.getDescription())
                .status(course.getStatus())
                .build();
    }
}
