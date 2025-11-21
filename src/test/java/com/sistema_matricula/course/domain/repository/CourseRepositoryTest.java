package com.sistema_matricula.course.domain.repository;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.course.domain.model.Status;
import com.sistema_matricula.course.util.CourseCreator;
import com.sistema_matricula.infrastructure.exception.BadRequestException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class CourseRepositoryTest {

    @Autowired
    private CourseRepository courseRepository;

    @Test
    @DisplayName("Deve salvar um course no banco de dados")
    void save_PersistCourse_WhenSuccessful() {
        Course course = CourseCreator.createCourseToBeSaved();
        Course savedCourse = courseRepository.save(course);

        assertNotNull(savedCourse.getId());
        assertEquals(course.getName(), savedCourse.getName());
        assertEquals(course.getDescription(), savedCourse.getDescription());
        assertEquals(course.getStatus(), savedCourse.getStatus());
    }

    @Test
    @DisplayName("Deve buscar um course pelo id")
    void findById_FindCourseById_WhenSuccessful() {
        Course course = CourseCreator.createCourseToBeSaved();
        courseRepository.save(course);

        Course foundCourse = courseRepository.findById(course.getId())
                .orElseThrow(() -> new BadRequestException("Course não encontrado"));

        assertNotNull(foundCourse.getId());
        assertEquals(course.getName(), foundCourse.getName());
        assertEquals(course.getDescription(), foundCourse.getDescription());
        assertEquals(course.getStatus(), foundCourse.getStatus());
    }

    @Test
    @DisplayName("Deve buscar todos os courses")
    void findAll_FindAllCourses_WhenSuccessful() {
        Course course = CourseCreator.createCourseToBeSaved();
        courseRepository.save(course);

        Iterable<Course> courses = courseRepository.findAll();
        assertTrue(courses.iterator().hasNext());
    }

    @Test
    @DisplayName("Deve excluir um course pelo id")
    void deleteById_DeleteCourseById_WhenSuccessful() {
        Course course = CourseCreator.createCourseToBeSaved();
        courseRepository.save(course);

        courseRepository.deleteById(course.getId());

        assertFalse(courseRepository.findById(course.getId()).isPresent());
    }

    @Test
    @DisplayName("Deve atualizar um course")
    void update_UpdateCourse_WhenSuccessful() {
        Course course = CourseCreator.createCourseToBeSaved();
        courseRepository.save(course);

        course.setName("Curso Atualizado");
        course.setDescription("Descrição atualizada do curso");
        course.setStatus(Status.CLOSED);

        courseRepository.save(course);

        Course updatedCourse = courseRepository.findById(course.getId())
                .orElseThrow(() -> new BadRequestException("Course não encontrado"));

        assertEquals("Curso Atualizado", updatedCourse.getName());
        assertEquals("Descrição atualizada do curso", updatedCourse.getDescription());
        assertEquals(Status.CLOSED, updatedCourse.getStatus());
    }
}

