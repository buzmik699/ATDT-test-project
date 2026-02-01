package buzmakov.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record StudentDto(
        Integer id,
        @NotBlank String name,
        @Email
        @NotBlank String email,
        @Valid ProfileDto profile
) {
}
