package test.json_view.demo.controller.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import test.json_view.demo.data.dto.request.UserRequestDto;
import test.json_view.demo.data.dto.response.UserResponseDto;
import test.json_view.demo.service.UserService;
import test.json_view.demo.utils.TestUtils;

import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@SpringBootTest
@AutoConfigureMockMvc
public class UserControllerImplTest {
	
	@Autowired
	private ObjectMapper objectMapper;
	@Autowired
	private MockMvc mockMvc;
	@MockitoBean
	private UserService userService;
	
	private static UUID testUserId;
	private static UserResponseDto userResponseDto;
	private static UserRequestDto userRequestDto;
	
	@BeforeAll
	static void init() {
		userResponseDto = TestUtils.testUserResponseDto();
		userRequestDto = TestUtils.testUserRequestDto();
		testUserId = userResponseDto.id();
	}
	
	@Test
	@DisplayName("GET /api/v1/users - успешное получение всех пользователей (UserSummary)")
	void getAll_ShouldReturnUsersListWithSummaryView() throws Exception {
		when(userService.getAllUsers()).thenReturn(List.of(userResponseDto));

		mockMvc.perform(get("/api/v1/users")
						.contentType(MediaType.APPLICATION_JSON))
				.andExpect(status().isOk())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$").isArray())
				.andExpect(jsonPath("$.length()").value(1))
				
				// UserSummary view: должны быть только поля с @JsonView(Views.UserSummary.class)
				.andExpect(jsonPath("$[0].id").value(testUserId.toString()))
				.andExpect(jsonPath("$[0].name").value("Вася"))
				.andExpect(jsonPath("$[0].lastName").value("Пупкин"))
				.andExpect(jsonPath("$[0].email").value("V4syan@example.com"))
				
				// UserSummary view: НЕ должны быть поля только с @JsonView(Views.UserDetails.class)
				.andExpect(jsonPath("$[0].birthDate").doesNotExist())
				.andExpect(jsonPath("$[0].createdAt").doesNotExist())
				.andExpect(jsonPath("$[0].updatedAt").doesNotExist())
				.andExpect(jsonPath("$[0].orders").doesNotExist());
		
		verify(userService).getAllUsers();
	}
	
	@Test
	@DisplayName("POST /api/v1/users - успешное создание пользователя")
	void create_WithValidRequest_ShouldReturnCreated() throws Exception {
		when(userService.createUser(any(UserRequestDto.class))).thenReturn(userResponseDto);

		mockMvc.perform(post("/api/v1/users")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(userRequestDto)))
				.andExpect(status().isCreated())
				.andExpect(content().contentType(MediaType.APPLICATION_JSON))
				.andExpect(jsonPath("$.id").value(testUserId.toString()))
				.andExpect(jsonPath("$.name").value("Вася"))
				.andExpect(jsonPath("$.orders").doesNotExist());
		
		verify(userService).createUser(any(UserRequestDto.class));
	}
	
	@Test
	@DisplayName("GET /api/v1/users/{id} - проверка что все поля видны")
	void getUser_ShouldShowAllFields() throws Exception {
		when(userService.getUser(testUserId)).thenReturn(userResponseDto);

		mockMvc.perform(get("/api/v1/users/{id}", testUserId))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.birthDate").exists())
				.andExpect(jsonPath("$.createdAt").exists())
				.andExpect(jsonPath("$.updatedAt").exists())
				.andExpect(jsonPath("$.orders").exists());
		
		verify(userService).getUser(testUserId);
	}
}