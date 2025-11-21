package com.sistema_matricula.course.domain.service;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.course.domain.repository.CourseRepository;
import com.sistema_matricula.course.interfaces.dtos.CourseCreateDto;
import com.sistema_matricula.course.interfaces.dtos.CourseMapper;
import com.sistema_matricula.course.interfaces.dtos.CourseResponseDto;
import com.sistema_matricula.course.interfaces.dtos.CourseUpdateDto;
import com.sistema_matricula.course.util.CourseCreator;
import lombok.Getter;
import lombok.Setter;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentMatchers;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.lenient;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @InjectMocks
    private CourseServiceImpl courseService; // classe real sendo testada

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private CourseMapper courseMapper;

    @Getter
    @Setter
    private Long id = 1L;

    @BeforeEach
    void setUp() {

        PageImpl<Course> coursePage =
                new PageImpl<>(List.of(CourseCreator.createValidCourse()));

        lenient().when(courseRepository.findAll(ArgumentMatchers.any(PageRequest.class)))
                .thenReturn(coursePage);

        List<Course> courseList = List.of(CourseCreator.createValidCourse());
        lenient().when(courseRepository.findAll())
                .thenReturn(courseList);

        lenient().when(courseRepository.findById(ArgumentMatchers.anyLong()))
                .thenReturn(Optional.of(CourseCreator.createCourseWithId(id)));

        lenient().when(courseRepository.existsById(ArgumentMatchers.anyLong()))
                .thenReturn(true);

        lenient().when(courseRepository.save(ArgumentMatchers.any(Course.class)))
                .thenReturn(CourseCreator.createValidCourse());

        lenient().when(courseMapper.toEntity(ArgumentMatchers.any(CourseCreateDto.class)))
                .thenReturn(CourseCreator.createValidCourse());

        lenient().when(courseMapper.toResponseDto(ArgumentMatchers.any(Course.class)))
                .thenReturn(CourseCreator.createValidCourseResponseDto());

        lenient().doNothing()
                .when(courseRepository).deleteById(ArgumentMatchers.anyLong());
    }

    @Test
    @DisplayName("Deve criar um course")
    void create() {
        CourseCreateDto dto = CourseCreator.createCourseCreateDtoToBeSaved();
        CourseResponseDto expected = CourseCreator.createValidCourseResponseDto();

        CourseResponseDto actual = courseService.create(dto);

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

        lenient().when(courseMapper.toResponseDto(ArgumentMatchers.any(Course.class)))
                .thenReturn(expected);

        CourseResponseDto actual = courseService.update(expected.getId(), dto);

        assertNotNull(actual);
        assertEquals(expected.getName(), actual.getName());
        assertEquals(expected.getDescription(), actual.getDescription());
        assertEquals(expected.getStatus(), actual.getStatus());
    }

    @Test
    void getById() {
        Long id = this.getId();
        Long actual = courseService.getById(id).getId();

        assertNotNull(actual);
        BDDMockito.verify(courseRepository).findById(id);
    }

    @Test
    void getAll() {
        String expectedName = CourseCreator.createValidCourseResponseDto().getName();

        Page<CourseResponseDto> page = courseService.getAll(PageRequest.of(0, 10));

        assertNotNull(page);
        assertEquals(expectedName, page.getContent().getFirst().getName());
        assertEquals(1, page.getTotalElements());
    }

    // -----------------------------------------------------------------------
    // TEST DELETE
    // -----------------------------------------------------------------------

    @Test
    void delete() {
        Long id = this.getId();
        courseService.delete(id);
        BDDMockito.verify(courseRepository).deleteById(id);
    }

    @Test
    void findAll() {
        List<CourseResponseDto> list = courseService.findAll();

        assertNotNull(list);
        assertEquals(1, list.size());
        assertEquals(CourseCreator.createValidCourseResponseDto().getName(), list.get(0).getName());
    }
}

