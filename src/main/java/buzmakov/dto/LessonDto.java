package buzmakov.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * DTO урока курса.
 */
public record LessonDto(
        Integer id,
        @NotBlank String title,
        @NotBlank String content,
        @NotNull Integer courseId
) {
}
