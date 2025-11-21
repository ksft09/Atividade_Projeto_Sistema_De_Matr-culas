package com.sistema_matricula.enrollment.domain.service;

import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentCreateDto;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface EnrollmentService {

    EnrollmentResponseDto enroll(EnrollmentCreateDto dto);

    EnrollmentResponseDto getById(Long id);

    Page<EnrollmentResponseDto> getAll(Pageable pageable);

    List<EnrollmentResponseDto> findAll();

    void delete(Long id);
}
