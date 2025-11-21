package com.sistema_matricula.student.util;

import com.sistema_matricula.student.domain.model.Status;
import com.sistema_matricula.student.domain.model.Student;
import com.sistema_matricula.student.interfaces.dtos.StudentCreateDto;
import com.sistema_matricula.student.interfaces.dtos.StudentResponseDto;
import com.sistema_matricula.student.interfaces.dtos.StudentUpdateDto;

public class StudentCreator {

    public static Student createStudentToBeSaved() {
        return Student.builder()
                .name("Eros Vilela")
                .email("eros@example.com")
                .status(Status.ACTIVE)
                .build();
    }

    public static StudentCreateDto createStudentCreateDtoToBeSaved() {
        return StudentCreateDto.builder()
                .name("Eros Vilela")
                .email("eros@example.com")
                .build();
    }

    public static StudentUpdateDto createStudentUpdateDtoToBeSaved() {
        return StudentUpdateDto.builder()
                .name("Eros Silva")
                .email("eros.silva@example.com")
                .status(Status.SUSPENDED)
                .build();
    }

    public static Student createValidStudent() {
        return Student.builder()
                .id(1L)
                .name("Eros Vilela")
                .email("eros@example.com")
                .status(Status.ACTIVE)
                .build();
    }

    public static StudentResponseDto createValidStudentResponseDto() {
        Student validStudent = createValidStudent();
        return StudentResponseDto.builder()
                .id(validStudent.getId())
                .name(validStudent.getName())
                .email(validStudent.getEmail())
                .status(validStudent.getStatus())
                .build();
    }

    public static StudentResponseDto createValidUpdatedStudentResponseDto() {
        Student originalStudent = StudentCreator.createValidStudent();

        return StudentResponseDto.builder()
                .id(originalStudent.getId())
                .name("Eros Silva")
                .email("eros.silva@example.com")
                .status(Status.SUSPENDED)
                .build();
    }

    public static Student createValidUpdatedStudent() {
        Student originalStudent = StudentCreator.createValidStudent();

        return Student.builder()
                .id(originalStudent.getId())
                .name("Eros Silva")
                .email("eros.silva@example.com")
                .status(Status.SUSPENDED)
                .build();
    }

    public static Student createStudentWithId(Long id) {
        Student student = StudentCreator.createValidStudent();

        return Student.builder()
                .id(id)
                .name(student.getName())
                .email(student.getEmail())
                .status(student.getStatus())
                .build();
    }
}


