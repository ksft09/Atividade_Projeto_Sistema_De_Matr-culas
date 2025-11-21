package com.sistema_matricula.course.domain.service;

import com.sistema_matricula.course.interfaces.dtos.CourseCreateDto;
import com.sistema_matricula.course.interfaces.dtos.CourseResponseDto;
import com.sistema_matricula.course.interfaces.dtos.CourseUpdateDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService {

    CourseResponseDto create(CourseCreateDto dto);

    CourseResponseDto update(Long id, CourseUpdateDto dto);

    CourseResponseDto getById(Long id);

    Page<CourseResponseDto> getAll(Pageable pageable);

    void delete(Long id);

    List<CourseResponseDto> findAll();
}
