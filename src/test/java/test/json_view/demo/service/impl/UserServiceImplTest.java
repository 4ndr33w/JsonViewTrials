package test.json_view.demo.service.impl;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import test.json_view.demo.data.dto.request.UserRequestDto;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.data.dto.response.UserResponseDto;
import test.json_view.demo.data.entity.User;
import test.json_view.demo.data.mapper.OrderMapper;
import test.json_view.demo.data.mapper.ProductMapper;
import test.json_view.demo.data.mapper.UserMapper;
import test.json_view.demo.data.repository.UserRepository;
import test.json_view.demo.utils.TestUtils;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@ExtendWith(MockitoExtension.class)
public class UserServiceImplTest {
	
	@Mock
	private UserRepository userRepository;
	@Mock
	private UserMapper userMapper;
	@Mock
	private OrderMapper orderMapper;
	@Mock
	private ProductMapper productMapper;
	@InjectMocks
	private UserServiceImpl userService;
	
	@Test
	@DisplayName("createUser - успешное создание пользователя")
	void createUser_WhenValidRequest_ShouldReturnUserResponseDto() {
		UserRequestDto userRequestDto = TestUtils.testUserRequestDto();
		User user = TestUtils.testUserWithoutOrder();
		UserResponseDto userResponseDto = TestUtils.testUserResponseDto();

		when(userMapper.mapRequestToEntity(userRequestDto)).thenReturn(user);
		when(userRepository.save(user)).thenReturn(user);
		when(userMapper.mapEntityToResponse(user, null)).thenReturn(userResponseDto);

		UserResponseDto result = userService.createUser(userRequestDto);

		assertThat(result).isNotNull();
		assertThat(result.id()).isEqualTo(user.getId());
		assertThat(result.name()).isEqualTo(user.getName());
		assertThat(result.email()).isEqualTo(user.getEmail());
		
		verify(userMapper).mapRequestToEntity(userRequestDto);
		verify(userRepository).save(user);
		verify(userMapper).mapEntityToResponse(user, null);
	}
	
	@Test
	@DisplayName("getUser - успешное получение пользователя по ID")
	void getUser_WhenUserExists_ShouldReturnUserResponseDto() {
		User user = TestUtils.testUserWithOrder();
		UserResponseDto userResponseDto = TestUtils.testUserResponseDto();
		List<OrderResponseDto> orders = List.of(TestUtils.testOrderResponseDto());
		UUID userId = user.getId();

		when(userRepository.findById(userId)).thenReturn(Optional.of(user));
		when(userMapper.mapEntityToResponse(eq(user), any(List.class)))
				.thenReturn(userResponseDto);

		UserResponseDto result = userService.getUser(userId);

		assertThat(result).isNotNull();
		assertThat(result.id()).isEqualTo(userId);
		assertThat(result.orders()).isEqualTo(orders);

		verify(userRepository).findById(userId);
		verify(userMapper).mapEntityToResponse(eq(user), any(List.class));
	}

	@Test
	@DisplayName("getAllUsers - получение списка пользователей")
	void getAllUsers_WhenUsersExist_ShouldReturnList() {
		User user = TestUtils.testUserWithOrder();
		UserResponseDto dto = TestUtils.testUserResponseDto();
		UUID userId = user.getId();

		when(userRepository.findAll()).thenReturn(List.of(user));
		when(userMapper.mapEntityToResponse(user, null)).thenReturn(dto);

		List<UserResponseDto> result = userService.getAllUsers();
		
		assertThat(result.get(0).id()).isEqualTo(userId);
		assertThat(result)
				.hasSize(1)
				.extracting(UserResponseDto::name)
				.containsExactly("Вася");

		verify(userRepository).findAll();
		verify(userMapper).mapEntityToResponse(user, null);
	}
}