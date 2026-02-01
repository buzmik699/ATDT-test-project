package buzmakov.dto;

import jakarta.validation.constraints.NotBlank;


public record ProfileDto(
        Integer id,
        @NotBlank String city,
        @NotBlank String phone
) {
}
