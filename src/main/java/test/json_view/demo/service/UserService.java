package test.json_view.demo.service;

import test.json_view.demo.data.dto.request.UserRequestDto;
import test.json_view.demo.data.dto.request.UserUpdateDto;
import test.json_view.demo.data.dto.response.UserResponseDto;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface UserService {

	UserResponseDto createUser(UserRequestDto request);
	UserResponseDto updateUser(UserUpdateDto update, UUID id);
	UserResponseDto getUser(UUID id);
	void deleteUser(UUID id);
	List<UserResponseDto> getAllUsers();
}