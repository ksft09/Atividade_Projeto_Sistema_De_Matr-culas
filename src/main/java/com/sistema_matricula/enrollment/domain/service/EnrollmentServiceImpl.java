package com.sistema_matricula.enrollment.domain.service;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.course.domain.repository.CourseRepository;
import com.sistema_matricula.enrollment.domain.model.Enrollment;
import com.sistema_matricula.enrollment.domain.repository.EnrollmentRepository;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentCreateDto;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentMapper;
import com.sistema_matricula.enrollment.interfaces.dtos.EnrollmentResponseDto;
import com.sistema_matricula.enrollment.interfaces.rest.EnrollmentController;
import com.sistema_matricula.infrastructure.exception.BadRequestException;
import com.sistema_matricula.student.domain.model.Student;
import com.sistema_matricula.student.domain.repository.StudentRepository;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
@Transactional
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentMapper mapper;

    public EnrollmentServiceImpl(
            EnrollmentRepository enrollmentRepository,
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            EnrollmentMapper mapper) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.mapper = mapper;
    }

    @Override
    public EnrollmentResponseDto enroll(EnrollmentCreateDto dto) {

        if (enrollmentRepository.existsByStudentIdAndCourseId(dto.getStudentId(), dto.getCourseId())) {
            throw new BadRequestException("Student já matriculado nesse curso.");
        }

        Student student = studentRepository.findById(dto.getStudentId())
                .orElseThrow(() -> new BadRequestException("Student não encontrado"));

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new BadRequestException("Course não encontrado"));

        Enrollment enrollment = Enrollment.builder()
                .student(student)
                .course(course)
                .enrollmentDate(LocalDateTime.now())
                .build();

        Enrollment saved = enrollmentRepository.save(enrollment);

        EnrollmentResponseDto response = mapper.toResponseDto(saved);
        addLinks(response);

        return response;
    }

    @Override
    public EnrollmentResponseDto getById(Long id) {
        Enrollment e = enrollmentRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Enrollment não encontrado"));

        EnrollmentResponseDto dto = mapper.toResponseDto(e);
        addLinks(dto);
        return dto;
    }

    @Override
    public Page<EnrollmentResponseDto> getAll(Pageable pageable) {
        return enrollmentRepository.findAll(pageable)
                .map(e -> {
                    EnrollmentResponseDto dto = mapper.toResponseDto(e);
                    addLinks(dto);
                    return dto;
                });
    }

    @Override
    public List<EnrollmentResponseDto> findAll() {
        return enrollmentRepository.findAll().stream()
                .map(e -> {
                    EnrollmentResponseDto dto = mapper.toResponseDto(e);
                    addLinks(dto);
                    return dto;
                }).toList();
    }

    @Override
    public void delete(Long id) {
        if (!enrollmentRepository.existsById(id)) {
            throw new BadRequestException("Enrollment não encontrado");
        }
        enrollmentRepository.deleteById(id);
    }

    private void addLinks(EnrollmentResponseDto dto) {
        Long id = dto.getId();
        dto.add(linkTo(methodOn(EnrollmentController.class).getById(id)).withSelfRel());
        dto.add(linkTo(methodOn(EnrollmentController.class).getAll(0, 10, "id", "asc")).withRel("enrollments"));
        dto.add(linkTo(methodOn(EnrollmentController.class).delete(id)).withRel("delete"));
    }
}
