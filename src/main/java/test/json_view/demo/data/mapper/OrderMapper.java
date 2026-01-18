package test.json_view.demo.data.mapper;

import org.mapstruct.DecoratedWith;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;
import test.json_view.demo.data.entity.Order;
import test.json_view.demo.data.entity.Product;
import test.json_view.demo.data.entity.User;
import test.json_view.demo.data.mapper.decorator.OrderMapperDecorator;

import java.util.List;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(
		componentModel = "spring",
		uses = OrderMapperDecorator.class,
		unmappedTargetPolicy = ReportingPolicy.IGNORE
)
@DecoratedWith(OrderMapperDecorator.class)
public interface OrderMapper {

	Order mapToEntity(User user , List<Product> products);
	OrderResponseDto mapToResponse(Order order, List<ProductResponseDto> products);
}
