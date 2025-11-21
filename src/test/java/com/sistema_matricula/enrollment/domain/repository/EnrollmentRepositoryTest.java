package com.sistema_matricula.enrollment.domain.repository;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.course.domain.repository.CourseRepository;
import com.sistema_matricula.course.util.CourseCreator;
import com.sistema_matricula.enrollment.domain.model.Enrollment;
import com.sistema_matricula.enrollment.util.EnrollmentCreator;
import com.sistema_matricula.infrastructure.exception.BadRequestException;
import com.sistema_matricula.student.domain.model.Student;
import com.sistema_matricula.student.domain.repository.StudentRepository;
import com.sistema_matricula.student.util.StudentCreator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class EnrollmentRepositoryTest {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Test
    @DisplayName("Deve salvar uma matrícula com sucesso")
    void save_PersistEnrollment_WhenSuccessful() {

        Student student = studentRepository.save(StudentCreator.createStudentToBeSaved());
        Course course = courseRepository.save(CourseCreator.createCourseToBeSaved());
        Enrollment enrollment = EnrollmentCreator.createEnrollmentToBeSaved(student, course);

        Enrollment saved = enrollmentRepository.save(enrollment);

        assertNotNull(saved.getId());
        assertEquals(student.getId(), saved.getStudent().getId());
        assertEquals(course.getId(), saved.getCourse().getId());
        assertNotNull(saved.getEnrollmentDate());
    }

    @Test
    @DisplayName("Deve buscar por id")
    void findById_FindEnrollment_WhenSuccessful() {
        Student student = studentRepository.save(StudentCreator.createStudentToBeSaved());
        Course course = courseRepository.save(CourseCreator.createCourseToBeSaved());
        Enrollment enrollment = enrollmentRepository.save(
                EnrollmentCreator.createEnrollmentToBeSaved(student, course)
        );

        Enrollment found = enrollmentRepository.findById(enrollment.getId())
                .orElseThrow(() -> new BadRequestException("Enrollment não encontrado"));

        assertEquals(enrollment.getId(), found.getId());
        assertEquals(student.getId(), found.getStudent().getId());
    }

    @Test
    @DisplayName("Deve retornar true se matrícula existir")
    void existsByStudentIdAndCourseId_ReturnsTrue() {

        Student student = studentRepository.save(StudentCreator.createStudentToBeSaved());
        Course course = courseRepository.save(CourseCreator.createCourseToBeSaved());

        enrollmentRepository.save(EnrollmentCreator.createEnrollmentToBeSaved(student, course));

        boolean exists = enrollmentRepository.existsByStudentIdAndCourseId(student.getId(), course.getId());

        assertTrue(exists);
    }

    @Test
    @DisplayName("Deve deletar matrícula")
    void delete_DeleteEnrollment_WhenSuccessful() {

        Student student = studentRepository.save(StudentCreator.createStudentToBeSaved());
        Course course = courseRepository.save(CourseCreator.createCourseToBeSaved());
        Enrollment enrollment = enrollmentRepository.save(
                EnrollmentCreator.createEnrollmentToBeSaved(student, course)
        );

        enrollmentRepository.deleteById(enrollment.getId());

        assertFalse(enrollmentRepository.findById(enrollment.getId()).isPresent());
    }
}