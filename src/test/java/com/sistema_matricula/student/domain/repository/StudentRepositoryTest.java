package com.sistema_matricula.student.domain.repository;

import com.sistema_matricula.infrastructure.exception.BadRequestException;
import com.sistema_matricula.student.domain.model.Status;
import com.sistema_matricula.student.domain.model.Student;
import com.sistema_matricula.student.util.StudentCreator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
@ActiveProfiles("test")
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    @DisplayName("Deve salvar um estudante no banco de dados")
    void save_PersistStudent_WhenSuccessful() {
        Student student = StudentCreator.createStudentToBeSaved();
        Student savedStudent = studentRepository.save(student);

        assertNotNull(savedStudent.getId());
        assertEquals(student.getName(), savedStudent.getName());
        assertEquals(student.getEmail(), savedStudent.getEmail());
        assertEquals(student.getStatus(), savedStudent.getStatus());
    }

    @Test
    @DisplayName("Deve buscar um estudante pelo id")
    void findById_FindStudentById_WhenSuccessful() {
        Student student = StudentCreator.createStudentToBeSaved();
        studentRepository.save(student);

        Student foundStudent = studentRepository.findById(student.getId())
                .orElseThrow(() -> new BadRequestException("Student não encontrado"));

        assertNotNull(foundStudent.getId());
        assertEquals(student.getName(), foundStudent.getName());
        assertEquals(student.getEmail(), foundStudent.getEmail());
        assertEquals(student.getStatus(), foundStudent.getStatus());
    }

    @Test
    @DisplayName("Deve buscar todos os estudantes")
    void findAll_FindAllStudents_WhenSuccessful() {
        Student student = StudentCreator.createStudentToBeSaved();
        studentRepository.save(student);

        Iterable<Student> students = studentRepository.findAll();
        assertTrue(students.iterator().hasNext());
    }

    @Test
    @DisplayName("Deve excluir um estudante pelo id")
    void deleteById_DeleteStudentById_WhenSuccessful() {
        Student student = StudentCreator.createStudentToBeSaved();
        studentRepository.save(student);

        studentRepository.deleteById(student.getId());

        assertFalse(studentRepository.findById(student.getId()).isPresent());
    }

    @Test
    @DisplayName("Deve atualizar um estudante")
    void update_UpdateStudent_WhenSuccessful() {
        Student student = StudentCreator.createStudentToBeSaved();
        studentRepository.save(student);

        student.setName("Nome Atualizado");
        student.setEmail("novo.email@example.com");
        student.setStatus(Status.SUSPENDED);

        studentRepository.save(student);

        Student updatedStudent = studentRepository.findById(student.getId())
                .orElseThrow(() -> new BadRequestException("Student não encontrado"));

        assertEquals("Nome Atualizado", updatedStudent.getName());
        assertEquals("novo.email@example.com", updatedStudent.getEmail());
        assertEquals(Status.SUSPENDED, updatedStudent.getStatus());
    }

}

