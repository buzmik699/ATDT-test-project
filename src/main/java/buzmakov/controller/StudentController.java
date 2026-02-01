package buzmakov.controller;

import buzmakov.dto.StudentDto;
import buzmakov.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true)
public class StudentController {

    StudentService studentService;

    @GetMapping
    public List<StudentDto> findAll() {
        return studentService.getAll();
    }

    @GetMapping("/{id}")
    public StudentDto findById(@PathVariable final Integer id) {
        return studentService.getById(id);
    }

    @GetMapping("/email/{email}")
    public StudentDto findByEmail(@PathVariable final String email) {
        return studentService.getByEmail(email);
    }

    @PostMapping
    public ResponseEntity<StudentDto> create(@Valid @RequestBody final StudentDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.create(dto));
    }

    @PutMapping("/{id}")
    public StudentDto updateById(@PathVariable final Integer id, @Valid @RequestBody final StudentDto dto) {
        return studentService.updateById(id, dto);
    }

    @PutMapping("/email/{email}")
    public StudentDto updateByEmail(@PathVariable final String email, @Valid @RequestBody final StudentDto dto) {
        return studentService.updateByEmail(email, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable final Integer id) {
        studentService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/email/{email}")
    public ResponseEntity<Void> deleteByEmail(@PathVariable final String email) {
        studentService.deleteByEmail(email);
        return ResponseEntity.noContent().build();
    }
}

