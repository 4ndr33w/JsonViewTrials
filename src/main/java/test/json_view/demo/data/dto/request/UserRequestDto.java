package test.json_view.demo.data.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;

import java.time.LocalDate;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record UserRequestDto(
		@NotBlank
		String name,
		String lastName,
		
		@NotBlank
		@Email(message = "Invalid email")
		String email,
		@Past(message = "Дата рождения не может быть в будущем")
		LocalDate birthDate
) {
}