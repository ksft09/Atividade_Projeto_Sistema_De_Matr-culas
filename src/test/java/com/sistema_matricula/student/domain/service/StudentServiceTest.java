package com.sistema_matricula.student.domain.service;

import com.sistema_matricula.student.domain.model.Student;
import com.sistema_matricula.student.domain.repository.StudentRepository;
import com.sistema_matricula.student.interfaces.dtos.StudentCreateDto;
import com.sistema_matricula.student.interfaces.dtos.StudentMapper;
import com.sistema_matricula.student.interfaces.dtos.StudentResponseDto;
import com.sistema_matricula.student.interfaces.dtos.StudentUpdateDto;
import com.sistema_matricula.student.util.StudentCreator;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import lombok.Getter;
import lombok.Setter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {

    @InjectMocks
    private StudentServiceImpl studentService; // classe real sendo testada

    @Mock
    private StudentRepository studentRepository;

    @Mock
    private StudentMapper studentMapper;

    @Getter
    @Setter
    private Long id = 1L;

    @BeforeEach
    void setUp() {

        PageImpl<Student> studentPage =
                new PageImpl<>(List.of(StudentCreator.createValidStudent()));

        lenient().when(studentRepository.findAll(ArgumentMatchers.any(PageRequest.class)))
                .thenReturn(studentPage);

        List<Student> studentList = List.of(StudentCreator.createValidStudent());
        lenient().when(studentRepository.findAll())
                .thenReturn(studentList);

        lenient().when(studentRepository.findById(ArgumentMatchers.anyLong()))
                .thenReturn(Optional.of(StudentCreator.createStudentWithId(id)));

        lenient().when(studentRepository.existsById(ArgumentMatchers.anyLong()))
                .thenReturn(true);

        lenient().when(studentRepository.save(ArgumentMatchers.any(Student.class)))
                .thenReturn(StudentCreator.createValidStudent());

        lenient().when(studentMapper.toEntity(ArgumentMatchers.any(StudentCreateDto.class)))
                .thenReturn(StudentCreator.createValidStudent());

        lenient().when(studentMapper.toResponseDto(ArgumentMatchers.any(Student.class)))
                .thenReturn(StudentCreator.createValidStudentResponseDto());

        lenient().doNothing().when(studentRepository).delete(ArgumentMatchers.any(Student.class));
    }


    @Test
    @DisplayName("Deve criar um estudante")
    void create() {
        StudentCreateDto dto = StudentCreator.createStudentCreateDtoToBeSaved();
        StudentResponseDto expected = StudentCreator.createValidStudentResponseDto();

        StudentResponseDto actual = studentService.create(dto);

        assertNotNull(actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getEmail(), actual.getEmail());
        assertEquals(expected.getStatus(), actual.getStatus());
    }


    @Test
    @DisplayName("Deve atualizar um estudante")
    void update() {
        StudentUpdateDto dto = StudentCreator.createStudentUpdateDtoToBeSaved();
        StudentResponseDto expected = StudentCreator.createValidUpdatedStudentResponseDto();

        lenient().when(studentMapper.toResponseDto(ArgumentMatchers.any(Student.class)))
                .thenReturn(expected);

        StudentResponseDto actual = studentService.update(expected.getId(), dto);

        assertNotNull(actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getEmail(), actual.getEmail());
        assertEquals(expected.getStatus(), actual.getStatus());
    }


    @Test
    void getById() {
        Long id = this.getId();
        Long actual = studentService.getById(id).getId();

        assertNotNull(actual);
        BDDMockito.verify(studentRepository).findById(id);
    }


    @Test
    void getAll() {
        String expectedName = StudentCreator.createValidStudentResponseDto().getName();

        Page<StudentResponseDto> page = studentService.getAll(PageRequest.of(0, 10));

        assertNotNull(page);
        assertEquals(expectedName, page.getContent().getFirst().getName());
        assertEquals(1, page.getTotalElements());
    }



    @Test
    void delete() {
        Long id = this.getId();
        studentService.delete(id);
        BDDMockito.verify(studentRepository).deleteById(id);
    }


    @Test
    void findAll() {
        List<StudentResponseDto> list = studentService.findAll();

        assertNotNull(list);
        assertEquals(1, list.size());
        assertEquals(StudentCreator.createValidStudentResponseDto().getName(), list.get(0).getName());
    }


}

