package test.json_view.demo.service;

import test.json_view.demo.data.dto.request.OrderRequestDto;
import test.json_view.demo.data.dto.response.OrderResponseDto;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface OrderService {
	
	OrderResponseDto createOrder(OrderRequestDto request);
	OrderResponseDto getOrderById(UUID id);
	List<OrderResponseDto> getOrdersByUserId(UUID userId);
	OrderResponseDto updateOrder(OrderRequestDto request, UUID id);
}