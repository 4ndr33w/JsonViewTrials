package test.json_view.demo.controller;

import com.fasterxml.jackson.annotation.JsonView;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import test.json_view.demo.data.dto.request.UserRequestDto;
import test.json_view.demo.data.dto.request.UserUpdateDto;
import test.json_view.demo.data.dto.response.UserResponseDto;
import test.json_view.demo.data.views.Views;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RequestMapping("/api/v1/users")
public interface UserController {
	
	@GetMapping("/{id}")
	ResponseEntity<UserResponseDto> getUser(@PathVariable UUID id);
	
	@PostMapping
	@JsonView(Views.UserSummary.class)
	ResponseEntity<UserResponseDto> create(@RequestBody UserRequestDto request);
	
	@PatchMapping("/{userId}")
	ResponseEntity<UserResponseDto> update (@RequestBody UserUpdateDto update, @PathVariable UUID userId);
	
	@DeleteMapping("/{id}")
	ResponseEntity<?> delete(@PathVariable UUID id);
	
	@GetMapping
	@JsonView(Views.UserSummary.class)
	ResponseEntity<List<UserResponseDto>> getAll();
}
