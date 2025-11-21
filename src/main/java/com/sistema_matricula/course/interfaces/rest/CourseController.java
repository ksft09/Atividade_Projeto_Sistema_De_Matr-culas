package com.sistema_matricula.course.interfaces.rest;


import com.sistema_matricula.course.domain.service.CourseService;
import com.sistema_matricula.course.interfaces.dtos.CourseCreateDto;
import com.sistema_matricula.course.interfaces.dtos.CourseResponseDto;
import com.sistema_matricula.course.interfaces.dtos.CourseUpdateDto;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/v1/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<CourseResponseDto> create(@Valid @RequestBody CourseCreateDto dto) {
        CourseResponseDto created = courseService.create(dto);
        return ResponseEntity.status(201).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CourseResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody CourseUpdateDto dto) {

        CourseResponseDto updated = courseService.update(id, dto);
        return ResponseEntity.ok(updated);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CourseResponseDto> getById(@PathVariable Long id) {
        CourseResponseDto dto = courseService.getById(id);
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/all")
    public List<CourseResponseDto> findAll() {
        List<CourseResponseDto> result = courseService.findAll();
        return ResponseEntity.ok(result).getBody();
    }

    @GetMapping
    public ResponseEntity<Page<CourseResponseDto>> getAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sort,
            @RequestParam(defaultValue = "asc") String direction) {

        Sort sorting = direction.equalsIgnoreCase("desc")
                ? Sort.by(sort).descending()
                : Sort.by(sort).ascending();

        Pageable pageable = PageRequest.of(page, size, sorting);
        Page<CourseResponseDto> result = courseService.getAll(pageable);

        return ResponseEntity.ok(result);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        courseService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
