package test.json_view.demo.data.dto.response;

import com.fasterxml.jackson.annotation.JsonView;
import test.json_view.demo.data.views.Views;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record UserResponseDto(
		@JsonView(Views.UserSummary.class)
		UUID id,
		@JsonView(Views.UserSummary.class)
		String name,
		@JsonView(Views.UserSummary.class)
		String lastName,
		@JsonView(Views.UserSummary.class)
		String email,
		@JsonView(Views.UserDetails.class)
		String birthDate,
		@JsonView(Views.UserDetails.class)
		String createdAt,
		@JsonView(Views.UserDetails.class)
		String updatedAt,
		@JsonView(Views.UserDetails.class)
		List<OrderResponseDto> orders
) {}