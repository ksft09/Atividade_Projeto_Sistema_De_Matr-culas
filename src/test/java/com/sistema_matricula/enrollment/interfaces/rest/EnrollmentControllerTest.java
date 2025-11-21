package com.sistema_matricula.enrollment.interfaces.rest;

import com.sistema_matricula.enrollment.domain.service.EnrollmentService;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentCreateDto;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentResponseDto;
import com.sistema_matricula.enrollment.util.EnrollmentCreator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class EnrollmentControllerTest {

    @InjectMocks
    private EnrollmentController controller;

    @Mock
    private EnrollmentService serviceMock;

    @BeforeEach
    void setup() {
        EnrollmentResponseDto dto = EnrollmentCreator.createValidEnrollmentResponseDto();

        PageImpl<EnrollmentResponseDto> page = new PageImpl<>(List.of(dto));
        lenient().when(serviceMock.getAll(ArgumentMatchers.any())).thenReturn(page);

        lenient().when(serviceMock.findAll()).thenReturn(List.of(dto));

        lenient().when(serviceMock.getById(1L)).thenReturn(dto);

        lenient().when(serviceMock.enroll(ArgumentMatchers.any(EnrollmentCreateDto.class)))
                .thenReturn(dto);

        lenient().doNothing().when(serviceMock).delete(1L);
    }

    @Test
    @DisplayName("Deve matricular aluno")
    void enroll() {
        EnrollmentCreateDto create = EnrollmentCreator.createEnrollmentCreateDto();
        EnrollmentResponseDto actual = controller.enroll(create).getBody();

        assertNotNull(actual);
        assertEquals(1L, actual.getStudentId());
        assertEquals(1L, actual.getCourseId());
    }

    @Test
    @DisplayName("Deve buscar por ID")
    void getById() {
        EnrollmentResponseDto dto = controller.getById(1L).getBody();

        assertNotNull(dto);
        verify(serviceMock).getById(1L);
    }

    @Test
    @DisplayName("Deve retornar página de matrículas")
    void getAll() {
        Page<EnrollmentResponseDto> page =
                controller.getAll(0, 10, "id", "asc").getBody();

        assertNotNull(page);
        assertEquals(1, page.getTotalElements());
    }

    @Test
    @DisplayName("Deve retornar lista não paginada")
    void findAll() {
        List<EnrollmentResponseDto> list = controller.findAll();

        assertEquals(1, list.size());
    }

    @Test
    @DisplayName("Deve deletar matrícula")
    void delete() {
        controller.delete(1L);

        verify(serviceMock).delete(1L);
    }
}
