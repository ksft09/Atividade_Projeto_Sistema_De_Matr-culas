package com.sistema_matricula.course.domain.repository;

import com.sistema_matricula.course.domain.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
