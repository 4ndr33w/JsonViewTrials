package test.json_view.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import test.json_view.demo.data.dto.request.UserRequestDto;
import test.json_view.demo.data.dto.request.UserUpdateDto;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;
import test.json_view.demo.data.dto.response.UserResponseDto;
import test.json_view.demo.data.entity.Order;
import test.json_view.demo.data.entity.User;
import test.json_view.demo.data.mapper.OrderMapper;
import test.json_view.demo.data.mapper.ProductMapper;
import test.json_view.demo.data.mapper.UserMapper;
import test.json_view.demo.data.repository.UserRepository;
import test.json_view.demo.exception.businessException.UserNotFoundException;
import test.json_view.demo.service.UserService;

import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

	private final UserRepository userRepository;
	private final UserMapper userMapper;
	private final OrderMapper orderMapper;
	private final ProductMapper productMapper;
	
	@Override
	@Transactional
	public UserResponseDto createUser(UserRequestDto request) {
		User user = userMapper.mapRequestToEntity(request);
		User savedUser = userRepository.save(user);

		return userMapper.mapEntityToResponse(savedUser, null);
	}
	
	@Override
	@Transactional
	public UserResponseDto updateUser(UserUpdateDto update, UUID id) {
		User existingUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
		User updatedUser = userMapper.mapUpdateToEntity(update, existingUser);
		
		return userMapper.mapEntityToResponse(updatedUser, null);
	}
	
	@Override
	@Transactional(readOnly = true)
	public UserResponseDto getUser(UUID id) {
		User existingUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
		List<Order> existingUserOrders = existingUser.getOrders();
		List<OrderResponseDto> orders = existingUserOrders.stream().map(x -> {
			List<ProductResponseDto> productResponseDtos = x.getProducts().stream().map(productMapper::mapToResponse).toList();
			return orderMapper.mapToResponse(x, productResponseDtos);
		}).toList();

		return userMapper.mapEntityToResponse(existingUser, orders);
	}
	
	@Override
	@Transactional
	public void deleteUser(UUID id) {
		User existingUser = userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
		
		// ToDo вынести эту логику в маппер (декоратор маппера)
		existingUser.setDeleted(true);
		existingUser.setDeletedAt(ZonedDateTime.now());
		existingUser.setDeletedBy(existingUser.getId());
	}
	
	@Override
	public List<UserResponseDto> getAllUsers() {
		List<User> users = userRepository.findAll();
		return users.stream().map(x -> {return userMapper.mapEntityToResponse(x, null);}).toList();
	}
}