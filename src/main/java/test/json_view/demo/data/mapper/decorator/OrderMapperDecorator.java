package test.json_view.demo.data.mapper.decorator;

import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;
import test.json_view.demo.data.entity.Order;
import test.json_view.demo.data.entity.Product;
import test.json_view.demo.data.entity.User;
import test.json_view.demo.data.enums.OrderStatus;
import test.json_view.demo.data.mapper.OrderMapper;

import java.math.BigDecimal;
import java.util.List;
import java.util.Objects;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Primary
@Setter
@Component
public abstract class OrderMapperDecorator implements OrderMapper {

	@Autowired
	@Qualifier("delegate")
	private OrderMapper delegate;

	@Override
	public OrderResponseDto mapToResponse(Order order, List<ProductResponseDto> products) {
		OrderResponseDto response = delegate.mapToResponse(order, products);
		BigDecimal totalPrice = response.products().stream()
				.map(ProductResponseDto::price)
				.filter(Objects ::nonNull)
				.reduce(BigDecimal.ZERO, BigDecimal::add);

		return new OrderResponseDto(
				order.getId(),
				order.getUser().getId(),
				response.products(),
				totalPrice,
				response.orderStatus());
	}
	
	@Override
	public Order mapToEntity(User user , List<Product> products) {
		Order order = new Order();
		order.setUser(user);
		order.setProducts(products);
		order.setOrderStatus(OrderStatus.CREATED);
		
		return order;
	}
}