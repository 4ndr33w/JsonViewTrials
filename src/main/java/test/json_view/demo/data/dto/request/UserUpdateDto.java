package test.json_view.demo.data.dto.request;

import java.time.LocalDate;

/**
*
* @version 1.0
* @author 4ndr33w
*/
public record UserUpdateDto(
		String name,
		String lastName
) {
}