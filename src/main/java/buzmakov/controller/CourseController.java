package buzmakov.controller;

import buzmakov.dto.CourseDto;
import buzmakov.dto.LessonDto;
import buzmakov.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class CourseController {

    CourseService courseService;

    @GetMapping
    public List<CourseDto> findAll() {
        return courseService.getAll();
    }

    @GetMapping("/{id}")
    public CourseDto findById(@PathVariable final Integer id) {
        return courseService.getById(id);
    }

    @GetMapping("/title/{title}")
    public CourseDto findByTitle(@PathVariable final String title) {
        return courseService.getByTitle(title);
    }

    @PostMapping
    public ResponseEntity<CourseDto> create(@Valid @RequestBody final CourseDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(courseService.create(dto));
    }

    @PutMapping("/{id}")
    public CourseDto updateById(@PathVariable final Integer id, @Valid @RequestBody final CourseDto dto) {
        return courseService.updateById(id, dto);
    }

    @PutMapping("/title/{title}")
    public CourseDto updateByTitle(@PathVariable final String title, @Valid @RequestBody final CourseDto dto) {
        return courseService.updateByTitle(title, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable final Integer id) {
        courseService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/title/{title}")
    public ResponseEntity<Void> deleteByTitle(@PathVariable final String title) {
        courseService.deleteByTitle(title);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{courseId}/lessons")
    public List<LessonDto> getLessons(@PathVariable final Integer courseId) {
        return courseService.getLessons(courseId);
    }
}
