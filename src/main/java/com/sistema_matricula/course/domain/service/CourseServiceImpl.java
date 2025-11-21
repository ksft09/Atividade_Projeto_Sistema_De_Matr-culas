package com.sistema_matricula.course.domain.service;

import com.sistema_matricula.course.domain.model.Course;
import com.sistema_matricula.course.domain.repository.CourseRepository;
import com.sistema_matricula.course.interfaces.dtos.CourseCreateDto;
import com.sistema_matricula.course.interfaces.dtos.CourseMapper;
import com.sistema_matricula.course.interfaces.dtos.CourseResponseDto;
import com.sistema_matricula.course.interfaces.dtos.CourseUpdateDto;
import com.sistema_matricula.course.interfaces.rest.CourseController;
import com.sistema_matricula.infrastructure.exception.BadRequestException;
import jakarta.transaction.Transactional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.linkTo;
import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

@Service
@Transactional
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseServiceImpl(CourseRepository courseRepository,
                             CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    @Override
    public CourseResponseDto create(CourseCreateDto dto) {
        Course entity = courseMapper.toEntity(dto);
        Course saved = courseRepository.save(entity);
        CourseResponseDto courseResponseDto = courseMapper.toResponseDto(saved);
        addHateoasLinks(courseResponseDto);
        return courseResponseDto;
    }

    @Override
    public CourseResponseDto update(Long id, CourseUpdateDto dto) {
        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Course not found: " + id));

        courseMapper.updateEntityFromUpdateDto(dto, existing);
        Course saved = courseRepository.save(existing);
        CourseResponseDto courseResponseDto = courseMapper.toResponseDto(saved);
        addHateoasLinks(courseResponseDto);
        return courseResponseDto;
    }

    @Override
    @Transactional(Transactional.TxType.SUPPORTS)
    public CourseResponseDto getById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new BadRequestException("Course not found: " + id));

        CourseResponseDto courseResponseDto = courseMapper.toResponseDto(course);
        addHateoasLinks(courseResponseDto);
        return courseResponseDto;
    }

    @Override
    @Transactional(Transactional.TxType.SUPPORTS)
    public Page<CourseResponseDto> getAll(Pageable pageable) {
        return courseRepository.findAll(pageable)
                .map(course -> {
                    CourseResponseDto courseResponseDto = courseMapper.toResponseDto(course);
                    addHateoasLinks(courseResponseDto);
                    return courseResponseDto;
                });
    }

    @Override
    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new BadRequestException("Course not found: " + id);
        }
        courseRepository.deleteById(id);
    }

    @Override
    @Transactional(Transactional.TxType.SUPPORTS)
    public List<CourseResponseDto> findAll() {
        return courseRepository.findAll().stream()
                .map(course -> {
                    CourseResponseDto courseResponseDto = courseMapper.toResponseDto(course);
                    addHateoasLinks(courseResponseDto);
                    return courseResponseDto;
                })
                .toList();
    }

    private static void addHateoasLinks(CourseResponseDto dto) {
        Long id = dto.getId();
        dto.add(linkTo(methodOn(CourseController.class).getById(id)).withSelfRel());
        dto.add(linkTo(methodOn(CourseController.class).getAll(0, 10, "id", "asc")).withRel("courses"));
        dto.add(linkTo(methodOn(CourseController.class).delete(id)).withRel("delete"));
        dto.add(linkTo(methodOn(CourseController.class).update(id, null)).withRel("update"));
    }
}