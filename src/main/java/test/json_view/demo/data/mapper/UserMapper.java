package test.json_view.demo.data.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.DecoratedWith;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;
import org.mapstruct.ReportingPolicy;
import test.json_view.demo.data.dto.request.UserRequestDto;
import test.json_view.demo.data.dto.request.UserUpdateDto;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.data.dto.response.UserResponseDto;
import test.json_view.demo.data.entity.User;
import test.json_view.demo.data.mapper.decorator.UserMapperDecorator;

import java.util.List;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(
		componentModel = "spring",
		uses = UserMapperDecorator.class,
		unmappedTargetPolicy = ReportingPolicy.IGNORE
)
@DecoratedWith(UserMapperDecorator.class)
public interface UserMapper {
	
	User mapRequestToEntity(UserRequestDto request);
	UserResponseDto mapEntityToResponse(User entity, List<OrderResponseDto> orders);
	
	@BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
	User mapUpdateToEntity(UserUpdateDto update, @MappingTarget User user);
}