package com.sistema_matricula.student.domain.service;

import com.sistema_matricula.infrastructure.exception.BadRequestException;
import com.sistema_matricula.student.domain.model.Student;
import com.sistema_matricula.student.domain.repository.StudentRepository;
import com.sistema_matricula.student.interfaces.dtos.StudentCreateDto;
import com.sistema_matricula.student.interfaces.dtos.StudentMapper;
import com.sistema_matricula.student.interfaces.dtos.StudentResponseDto;
import com.sistema_matricula.student.interfaces.dtos.StudentUpdateDto;
import com.sistema_matricula.student.interfaces.rest.StudentController;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

import static org.springframework.hateoas.server.core.DummyInvocationUtils.methodOn;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentServiceImpl(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    @Override
    public StudentResponseDto create(StudentCreateDto dto) {
        Student entity = studentMapper.toEntity(dto);
        Student saved = studentRepository.save(entity);
        StudentResponseDto studentResponseDto = studentMapper.toResponseDto(saved);
        addHateoasLinks(studentResponseDto);
        return studentResponseDto;
    }

    @Override
    public StudentResponseDto update(Long id, StudentUpdateDto dto) {
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Student not found: " + id));
        studentMapper.updateEntityFromUpdateDto(dto, existing);
        Student saved = studentRepository.save(existing);
        StudentResponseDto studentResponseDto = studentMapper.toResponseDto(saved);
        addHateoasLinks(studentResponseDto);
        return studentResponseDto;
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponseDto getById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Student not found: " + id));

        StudentResponseDto studentResponseDto = studentMapper.toResponseDto(student);
        addHateoasLinks(studentResponseDto);
        return studentResponseDto;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<StudentResponseDto> getAll(Pageable pageable) {
        return studentRepository.findAll(pageable)
                .map(student -> {
                    StudentResponseDto studentResponseDto = studentMapper.toResponseDto(student);
                    addHateoasLinks(studentResponseDto);
                    return studentResponseDto;
                });
    }

    @Override
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new BadRequestException("Student not found: " + id);
        }
        studentRepository.deleteById(id);
    }

    @Override
    public List<StudentResponseDto> findAll() {
        return studentRepository.findAll().stream()
                .map(student -> {
                    StudentResponseDto studentResponseDto = studentMapper.toResponseDto(student);
                    addHateoasLinks(studentResponseDto);
                    return studentResponseDto;
                })
                .toList();
    }

    private static void addHateoasLinks(StudentResponseDto dto) {
        Long id = dto.getId();
        dto.add(linkTo(methodOn(StudentController.class).getById(id)).withSelfRel());
        dto.add(linkTo(methodOn(StudentController.class).getAll(0, 10, "id", "asc")).withRel("students"));
        dto.add(linkTo(methodOn(StudentController.class).delete(id)).withRel("delete"));
        dto.add(linkTo(methodOn(StudentController.class).update(id, null)).withRel("update"));
    }
}
