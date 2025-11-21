package com.sistema_matricula.student.interfaces.rest;


import com.sistema_matricula.student.domain.service.StudentService;
import com.sistema_matricula.student.interfaces.dtos.StudentCreateDto;
import com.sistema_matricula.student.interfaces.dtos.StudentResponseDto;
import com.sistema_matricula.student.interfaces.dtos.StudentUpdateDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<StudentResponseDto> create(@Valid @RequestBody StudentCreateDto dto) {
        StudentResponseDto created = studentService.create(dto);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody StudentUpdateDto dto) {

        StudentResponseDto updated = studentService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDto> getById(@PathVariable Long id) {
        StudentResponseDto dto = studentService.getById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/all")
    public List<StudentResponseDto> findAll() {
        List<StudentResponseDto> result = studentService.findAll();
        return ResponseEntity.ok(result).getBody();
    }

    @GetMapping
    public ResponseEntity<Page<StudentResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sorting = direction.equalsIgnoreCase("desc")
                ? Sort.by(sort).descending()
                : Sort.by(sort).ascending();

        Pageable pageable = PageRequest.of(page, size, sorting);
        Page<StudentResponseDto> result = studentService.getAll(pageable);
        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
