package com.sistema_matricula.course.interfaces.rest;

import com.sistema_matricula.course.domain.service.CourseService;
import com.sistema_matricula.course.interfaces.dtos.CourseCreateDto;
import com.sistema_matricula.course.interfaces.dtos.CourseResponseDto;
import com.sistema_matricula.course.interfaces.dtos.CourseUpdateDto;
import com.sistema_matricula.course.util.CourseCreator;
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
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.lenient;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
class CourseControllerTest {

    @InjectMocks
    private CourseController courseController;

    @Mock
    private CourseService courseServiceMock;

    @BeforeEach
    void setUp() {
        PageImpl<CourseResponseDto> coursePage =
                new PageImpl<>(List.of(CourseCreator.createValidCourseResponseDto()));

        lenient().when(courseServiceMock.getAll(ArgumentMatchers.any()))
                .thenReturn(coursePage);

        List<CourseResponseDto> courseList = List.of(CourseCreator.createValidCourseResponseDto());
        lenient().when(courseServiceMock.findAll())
                .thenReturn(courseList);

        lenient().when(courseServiceMock.getById(ArgumentMatchers.anyLong()))
                .thenReturn(CourseCreator.createValidCourseResponseDto());

        lenient().when(courseServiceMock.create(ArgumentMatchers.any(CourseCreateDto.class)))
                .thenReturn(CourseCreator.createValidCourseResponseDto());

        lenient().when(courseServiceMock.update(
                        ArgumentMatchers.anyLong(),
                        ArgumentMatchers.any(CourseUpdateDto.class)))
                .thenReturn(CourseCreator.createValidUpdatedCourseResponseDto());

        lenient().doNothing().when(courseServiceMock).delete(ArgumentMatchers.anyLong());
    }

    @Test
    @DisplayName("Deve criar um course")
    void create() {
        CourseCreateDto dto = CourseCreator.createCourseCreateDtoToBeSaved();
        CourseResponseDto expected = CourseCreator.createValidCourseResponseDto();
        CourseResponseDto actual = courseController.create(dto).getBody();

        assertNotNull(actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getDescription(), actual.getDescription());
        assertEquals(expected.getStatus(), actual.getStatus());
    }

    @Test
    @DisplayName("Deve atualizar um course")
    void update() {
        CourseUpdateDto dto = CourseCreator.createCourseUpdateDtoToBeSaved();
        CourseResponseDto expected = CourseCreator.createValidUpdatedCourseResponseDto();
        CourseResponseDto actual = courseController.update(expected.getId(), dto).getBody();

        assertNotNull(actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getDescription(), actual.getDescription());
        assertEquals(expected.getStatus(), actual.getStatus());
    }

    @Test
    @DisplayName("Deve buscar um course pelo id")
    void getById() {
        Long id = 1L;
        Long actual = Objects.requireNonNull(courseController.getById(id).getBody()).getId();

        assertNotNull(actual);
        verify(courseServiceMock).getById(id);
    }

    @Test
    @DisplayName("Deve buscar todos os courses paginados")
    void getAll() {
        String expectedName = CourseCreator.createValidCourseResponseDto().getName();

        Page<CourseResponseDto> asc =
                courseController.getAll(0, 10, "id", "asc").getBody();

        Page<CourseResponseDto> desc =
                courseController.getAll(0, 10, "id", "desc").getBody();

        assertNotNull(asc);
        assertNotNull(desc);

        assertEquals(expectedName, asc.getContent().getFirst().getName());
        assertEquals(1, asc.getTotalElements());

        assertEquals(expectedName, desc.getContent().getFirst().getName());
        assertEquals(1, desc.getTotalElements());
    }

    @Test
    @DisplayName("Deve retornar lista não paginada de courses")
    void findAll() {
        List<CourseResponseDto> list = courseController.findAll();

        assertNotNull(list);
        assertEquals(1, list.size());
        assertEquals(CourseCreator.createValidCourseResponseDto().getName(), list.get(0).getName());
    }

    @Test
    @DisplayName("Deve deletar um course")
    void delete() {
        Long id = 1L;
        courseController.delete(id);
        verify(courseServiceMock).delete(id);
    }
}