package buzmakov.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;


public record CourseDto(
        Integer id,
        @NotBlank String title,
        @NotBlank String description,
        List<LessonDto> lessons
) {
}
