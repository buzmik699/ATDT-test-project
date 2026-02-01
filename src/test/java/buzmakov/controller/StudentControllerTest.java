package buzmakov.controller;

import buzmakov.dto.ProfileDto;
import buzmakov.dto.StudentDto;
import buzmakov.service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.val;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Тесты контроллера StudentController.
 */
@WebMvcTest(controllers = StudentController.class)
class StudentControllerTest {

    @Autowired
    MockMvc mockMvc;
    @Autowired
    ObjectMapper objectMapper;
    @MockBean
    StudentService studentService;

    @Test
    @DisplayName("GET /api/students возвращает список студентов")
    void getAllStudents() throws Exception {
        val profile = new ProfileDto(1, "Moscow", "123");
        val student = new StudentDto(1, "Ivan", "ivan@test.com", profile);
        when(studentService.getAll()).thenReturn(List.of(student));
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].email").value("ivan@test.com"))
                .andExpect(jsonPath("$[0].profile.city").value("Moscow"));
    }

    @Test
    @DisplayName("POST /api/students создаёт студента")
    void createStudent() throws Exception {
        val request = new StudentDto(null, "Petr", "petr@test.com", new ProfileDto(null, "Kazan", "555"));
        val response = new StudentDto(10, request.name(), request.email(), request.profile());
        when(studentService.create(any(StudentDto.class))).thenReturn(response);
        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.id").value(10))
                .andExpect(jsonPath("$.profile.city").value("Kazan"));
    }
}
