package test.json_view.demo.utils;

import test.json_view.demo.data.dto.request.OrderRequestDto;
import test.json_view.demo.data.dto.request.ProductRequestDto;
import test.json_view.demo.data.dto.request.UserRequestDto;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;
import test.json_view.demo.data.dto.response.UserResponseDto;
import test.json_view.demo.data.entity.Order;
import test.json_view.demo.data.entity.Product;
import test.json_view.demo.data.entity.User;
import test.json_view.demo.data.enums.OrderStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public final class TestUtils {
	
	private TestUtils() {}
	
	public static UserRequestDto testUserRequestDto() {
		return new UserRequestDto(
				"Вася",
				"Пупкин",
				"V4syan@example.com",
				LocalDate.of(1990, 1, 1));
	}
	
	public static UserResponseDto testUserResponseDto() {
		return new UserResponseDto(
				UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"),
				"Вася",
				"Пупкин",
				"V4syan@example.com",
				"1990-01-01",
				"2025-01-01",
				"2025-01-01",
				List.of(testOrderResponseDto())
		);
	}
	
	public static User testUserWithOrder() {
		
		User user = User.builder()
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"))
				.name("Вася")
				.lastName("Пупкин")
				.email("V4syan@example.com")
				.birthDate(LocalDate.of(1990, 1, 1))
				.createdAt(ZonedDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZonedDateTime.now().getZone()))
				.updatedAt(ZonedDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZonedDateTime.now().getZone()))
				.build();
		
		Order order = Order.builder()
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"))
				.orderStatus(OrderStatus.CREATED)
				.user(user)
				.products(List.of(testProduct1(), testProduct2()))
				.createdAt(ZonedDateTime.now())
				.updatedAt(ZonedDateTime.now())
				.build();
		
		return User.builder()
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"))
				.name("Вася")
				.lastName("Пупкин")
				.email("V4syan@example.com")
				.birthDate(LocalDate.of(1990, 1, 1))
				.createdAt(ZonedDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZonedDateTime.now().getZone()))
				.updatedAt(ZonedDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZonedDateTime.now().getZone()))
				.orders(List.of(order))
				.build();
	}
	
	public static User testUserWithoutOrder() {
		return User.builder()
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"))
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"))
				.name("Вася")
				.lastName("Пупкин")
				.email("V4syan@example.com")
				.birthDate(LocalDate.of(1990, 1, 1))
				.createdAt(ZonedDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZonedDateTime.now().getZone()))
				.updatedAt(ZonedDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZonedDateTime.now().getZone()))
				.build();
	}
	
	public static ProductRequestDto testProductRequestDto1() {
		return new ProductRequestDto("Product 1", BigDecimal.valueOf(1000));
	}
	
	public static ProductRequestDto testProductRequestDto2() {
		return new ProductRequestDto("Product 2", BigDecimal.valueOf(1100));
	}
	
	public static Product testProduct1() {
		return Product.builder()
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f79"))
				.name("Product 1")
				.price(BigDecimal.valueOf(1000))
				.build();
	}
	
	public static Product testProduct2() {
		return Product.builder()
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f78"))
				.name("Product 2")
				.price(BigDecimal.valueOf(1100))
				.build();
	}
	
	public static ProductResponseDto testProductResponseDto1() {
		return new ProductResponseDto(
				UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f79"),
				"Product 1",
				BigDecimal.valueOf(1000));
	}
	
	public static ProductResponseDto testProductResponseDto2() {
		return new ProductResponseDto(
				UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f78"),
				"Product 2",
				BigDecimal.valueOf(1100));
	}
	
	public static OrderRequestDto testOrderRequestDto() {
		return new OrderRequestDto(
				UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"),
				List.of(
						UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f79"),
						UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f78")));
	}
	
	public static Order testOrder() {
		User user = User.builder()
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"))
				.name("Вася")
				.lastName("Пупкин")
				.email("V4syan@example.com")
				.birthDate(LocalDate.of(1990, 1, 1))
				.createdAt(ZonedDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZonedDateTime.now().getZone()))
				.updatedAt(ZonedDateTime.of(2025, 1, 1, 0, 0, 0, 0, ZonedDateTime.now().getZone()))
				.build();

		return Order.builder()
				.id(UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"))
				.orderStatus(OrderStatus.CREATED)
				.user(user)
				.products(List.of(testProduct1(), testProduct2()))
				.createdAt(ZonedDateTime.now())
				.updatedAt(ZonedDateTime.now())
				.build();
	}
	
	public static OrderResponseDto testOrderResponseDto() {
		return new OrderResponseDto(
				UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f76"),
				UUID.fromString("bc63d865-b59e-400f-91d1-00816d269f77"),
				List.of(testProductResponseDto1(), testProductResponseDto2()),
				BigDecimal.valueOf(2100),
				OrderStatus.CREATED
		);
	}
}