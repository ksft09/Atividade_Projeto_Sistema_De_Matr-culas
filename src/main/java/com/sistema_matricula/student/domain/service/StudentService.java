package com.sistema_matricula.student.domain.service;

import com.sistema_matricula.student.interfaces.dtos.StudentCreateDto;
import com.sistema_matricula.student.interfaces.dtos.StudentResponseDto;
import com.sistema_matricula.student.interfaces.dtos.StudentUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface StudentService {
    StudentResponseDto create(StudentCreateDto dto);

    StudentResponseDto update(Long id, StudentUpdateDto dto);

    StudentResponseDto getById(Long id);

    Page<StudentResponseDto> getAll(Pageable pageable);

    void delete(Long id);

    List<StudentResponseDto> findAll();
}
