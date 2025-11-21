package com.sistema_matricula.enrollment.domain.service;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.course.domain.repository.CourseRepository;
import com.sistema_matricula.course.util.CourseCreator;
import com.sistema_matricula.enrollment.domain.model.Enrollment;
import com.sistema_matricula.enrollment.domain.repository.EnrollmentRepository;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentCreateDto;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentMapper;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentResponseDto;
import com.sistema_matricula.enrollment.util.EnrollmentCreator;
import com.sistema_matricula.infrastructure.exception.BadRequestException;
import com.sistema_matricula.student.domain.model.Student;
import com.sistema_matricula.student.domain.repository.StudentRepository;
import com.sistema_matricula.student.util.StudentCreator;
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
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class EnrollmentServiceTest {

    @InjectMocks
    private EnrollmentServiceImpl enrollmentService;

    @Mock
    private EnrollmentRepository enrollmentRepository;

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private EnrollmentMapper mapper;

    @BeforeEach
    void setup() {
        Student student = StudentCreator.createValidStudent();
        Course course = CourseCreator.createValidCourse();
        Enrollment enrollment = Enrollment.builder()
                .id(1L)
                .student(student)
                .course(course)
                .enrollmentDate(LocalDateTime.now())
                .build();

        lenient().when(studentRepository.findById(1L)).thenReturn(Optional.of(student));
        lenient().when(courseRepository.findById(1L)).thenReturn(Optional.of(course));
        lenient().when(enrollmentRepository.existsByStudentIdAndCourseId(1L, 1L)).thenReturn(false);
        lenient().when(enrollmentRepository.save(ArgumentMatchers.any(Enrollment.class))).thenReturn(enrollment);
        lenient().when(mapper.toResponseDto(ArgumentMatchers.any(Enrollment.class)))
                .thenReturn(EnrollmentCreator.createValidEnrollmentResponseDto());

        PageImpl<Enrollment> page = new PageImpl<>(List.of(enrollment));
        lenient().when(enrollmentRepository.findAll(ArgumentMatchers.any(Pageable.class))).thenReturn(page);
        lenient().when(enrollmentRepository.findAll()).thenReturn(List.of(enrollment));
        lenient().when(enrollmentRepository.findById(1L)).thenReturn(Optional.of(enrollment));

        lenient().doNothing().when(enrollmentRepository).deleteById(1L);
        lenient().when(enrollmentRepository.existsById(1L)).thenReturn(true);
    }

    @Test
    @DisplayName("Deve matricular aluno com sucesso")
    void enroll() {
        EnrollmentCreateDto dto = EnrollmentCreator.createEnrollmentCreateDto();
        EnrollmentResponseDto response = enrollmentService.enroll(dto);

        assertNotNull(response);
        assertEquals(1L, response.getStudentId());
        assertEquals(1L, response.getCourseId());
    }

    @Test
    @DisplayName("Não deve permitir matrícula duplicada")
    void enroll_DuplicateEnrollment_ThrowsException() {
        lenient().when(enrollmentRepository.existsByStudentIdAndCourseId(1L, 1L)).thenReturn(true);

        assertThrows(BadRequestException.class,
                () -> enrollmentService.enroll(EnrollmentCreator.createEnrollmentCreateDto()));
    }

    @Test
    @DisplayName("Deve buscar matrícula pelo ID")
    void getById() {
        EnrollmentResponseDto dto = enrollmentService.getById(1L);

        assertNotNull(dto);
        verify(enrollmentRepository).findById(1L);
    }

    @Test
    @DisplayName("Deve retornar página de matrículas")
    void getAll() {
        Page<EnrollmentResponseDto> page = enrollmentService.getAll(PageRequest.of(0, 10));

        assertNotNull(page);
        assertEquals(1, page.getTotalElements());
    }

    @Test
    @DisplayName("Deve retornar lista não paginada")
    void findAll() {
        List<EnrollmentResponseDto> list = enrollmentService.findAll();

        assertEquals(1, list.size());
    }

    @Test
    @DisplayName("Deve deletar matrícula")
    void delete() {
        enrollmentService.delete(1L);

        verify(enrollmentRepository).deleteById(1L);
    }
}
