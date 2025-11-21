package com.sistema_matricula.student.domain.repository;

import com.sistema_matricula.student.domain.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
