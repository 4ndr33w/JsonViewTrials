package test.json_view.demo.controller.impl;

import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import test.json_view.demo.controller.UserController;
import test.json_view.demo.data.dto.request.UserRequestDto;
import test.json_view.demo.data.dto.request.UserUpdateDto;
import test.json_view.demo.data.dto.response.UserResponseDto;
import test.json_view.demo.service.UserService;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
public class UserControllerImpl implements UserController {
	
	private final UserService userService;
	
	@Override
	public ResponseEntity<UserResponseDto> getUser(UUID id) {
		return ResponseEntity.ok(userService.getUser(id));
	}
	
	@Override
	public ResponseEntity<UserResponseDto> create(@Valid UserRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(userService.createUser(request));
	}
	
	@Override
	public ResponseEntity<UserResponseDto> update(UserUpdateDto update, UUID userId) {
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(userService.updateUser(update, userId));
	}
	
	@Override
	public ResponseEntity<?> delete(UUID id) {
		userService.deleteUser(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	@Override
	public ResponseEntity<List<UserResponseDto>> getAll() {
		return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUsers());
	}
}