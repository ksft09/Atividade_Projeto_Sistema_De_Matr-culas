package com.sistema_matricula.student.interfaces.rest;

import com.sistema_matricula.student.domain.service.StudentService;
import com.sistema_matricula.student.interfaces.dtos.StudentCreateDto;
import com.sistema_matricula.student.interfaces.dtos.StudentResponseDto;
import com.sistema_matricula.student.interfaces.dtos.StudentUpdateDto;
import com.sistema_matricula.student.util.StudentCreator;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;

import java.util.List;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class StudentControllerTest {

    @InjectMocks
    private StudentController studentController;

    @Mock
    private StudentService studentServiceMock;

    @BeforeEach
    void setUp() {
        PageImpl<StudentResponseDto> studentPage =
                new PageImpl<>(List.of(StudentCreator.createValidStudentResponseDto()));

        lenient().when(studentServiceMock.getAll(ArgumentMatchers.any()))
                .thenReturn(studentPage);

        List<StudentResponseDto> studentList = List.of(StudentCreator.createValidStudentResponseDto());
        lenient().when(studentServiceMock.findAll())
                .thenReturn(studentList);

        lenient().when(studentServiceMock.getById(ArgumentMatchers.anyLong()))
                .thenReturn(StudentCreator.createValidStudentResponseDto());


        lenient().when(studentServiceMock.create(ArgumentMatchers.any(StudentCreateDto.class)))
                .thenReturn(StudentCreator.createValidStudentResponseDto());

        lenient().when(studentServiceMock.update(
                        ArgumentMatchers.anyLong(),
                        ArgumentMatchers.any(StudentUpdateDto.class)))
                .thenReturn(StudentCreator.createValidUpdatedStudentResponseDto());

        lenient().doNothing().when(studentServiceMock).delete(ArgumentMatchers.anyLong());
    }

    @Test
    @DisplayName("Deve criar um student")
    void create() {
        StudentCreateDto dto = StudentCreator.createStudentCreateDtoToBeSaved();
        StudentResponseDto expected = StudentCreator.createValidStudentResponseDto();
        StudentResponseDto actual = studentController.create(dto).getBody();

        assertNotNull(actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getEmail(), actual.getEmail());
        assertEquals(expected.getStatus(), actual.getStatus());
    }

    @Test
    @DisplayName("Deve atualizar um student")
    void update() {
        StudentUpdateDto dto = StudentCreator.createStudentUpdateDtoToBeSaved();
        StudentResponseDto expected = StudentCreator.createValidUpdatedStudentResponseDto();
        StudentResponseDto actual = studentController.update(expected.getId(), dto).getBody();

        assertNotNull(actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getEmail(), actual.getEmail());
        assertEquals(expected.getStatus(), actual.getStatus());
    }

    @Test
    @DisplayName("Deve buscar um student pelo id")
    void getById() {
        Long id = 1L;
        Long actual = Objects.requireNonNull(studentController.getById(id).getBody()).getId();

        assertNotNull(actual);
        BDDMockito.verify(studentServiceMock).getById(id);
    }

    @Test
    @DisplayName("Deve buscar todos os students paginados")
    void getAll() {
        String expectedName = StudentCreator.createValidStudentResponseDto().getName();

        Page<StudentResponseDto> asc = studentController.getAll(0, 10, "id", "asc").getBody();
        Page<StudentResponseDto> desc = studentController.getAll(0, 10, "id", "desc").getBody();

        assertNotNull(asc);
        assertNotNull(desc);

        assertEquals(expectedName, asc.getContent().getFirst().getName());
        assertEquals(1, asc.getTotalElements());

        assertEquals(expectedName, desc.getContent().getFirst().getName());
        assertEquals(1, desc.getTotalElements());
    }

    @Test
    @DisplayName("Deve retornar lista não paginada de students")
    void findAll() {
        List<StudentResponseDto> list = studentController.findAll();
        assertNotNull(list);
        assertEquals(1, list.size());
        assertEquals(StudentCreator.createValidStudentResponseDto().getName(), list.get(0).getName());
    }

    @Test
    @DisplayName("Deve deletar um student")
    void delete() {
        Long id = 1L;
        studentController.delete(id);
        BDDMockito.verify(studentServiceMock).delete(id);
    }

}

