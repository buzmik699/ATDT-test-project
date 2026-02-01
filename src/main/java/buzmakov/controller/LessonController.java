package buzmakov.controller;

import buzmakov.dto.LessonDto;
import buzmakov.service.LessonService;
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
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class LessonController {

    LessonService lessonService;

    @GetMapping
    public List<LessonDto> findAll() {
        return lessonService.getAll();
    }

    @GetMapping("/{id}")
    public LessonDto findById(@PathVariable final Integer id) {
        return lessonService.getById(id);
    }

    @GetMapping("/title/{title}")
    public LessonDto findByTitle(@PathVariable final String title) {
        return lessonService.getByTitle(title);
    }

    @PostMapping
    public ResponseEntity<LessonDto> create(@Valid @RequestBody final LessonDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(lessonService.create(dto));
    }

    @PutMapping("/{id}")
    public LessonDto updateById(@PathVariable final Integer id, @Valid @RequestBody final LessonDto dto) {
        return lessonService.updateById(id, dto);
    }

    @PutMapping("/title/{title}")
    public LessonDto updateByTitle(@PathVariable final String title, @Valid @RequestBody final LessonDto dto) {
        return lessonService.updateByTitle(title, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable final Integer id) {
        lessonService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/title/{title}")
    public ResponseEntity<Void> deleteByTitle(@PathVariable final String title) {
        lessonService.deleteByTitle(title);
        return ResponseEntity.noContent().build();
    }
}
