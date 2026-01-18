package test.json_view.demo.data.mapper.decorator;

import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.data.dto.response.UserResponseDto;
import test.json_view.demo.data.entity.User;
import test.json_view.demo.data.mapper.UserMapper;

import java.util.List;

/**
*
* @version 1.0
* @author 4ndr33w
*/
@Primary
@Setter
@Component
public abstract class UserMapperDecorator implements UserMapper {
	
	@Autowired
	@Qualifier("delegate")
	private UserMapper delegate;
	
	@Override
	public UserResponseDto mapEntityToResponse(User entity, List<OrderResponseDto> orders) {

		return new UserResponseDto(
				entity.getId(),
				entity.getName(),
				entity.getLastName(),
				entity.getEmail(),
				entity.getBirthDate().toString(),
				entity.getCreatedAt().toString(),
				entity.getUpdatedAt().toString(),
				orders);
	}
}