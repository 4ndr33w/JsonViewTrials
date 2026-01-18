package test.json_view.demo.controller.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import test.json_view.demo.controller.OrderController;
import test.json_view.demo.data.dto.request.OrderRequestDto;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.service.OrderService;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
public class OrderControllerImpl implements OrderController {
	
	private final OrderService orderService;
	
	@Override
	public ResponseEntity<OrderResponseDto> createOrder(OrderRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(orderService.createOrder(request));
	}
	
	@Override
	public ResponseEntity<OrderResponseDto> getOrderById(UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrderById(id));
	}
	
	@Override
	public ResponseEntity<List<OrderResponseDto>> getOrdersByUserId(UUID userId) {
		return ResponseEntity.status(HttpStatus.OK).body(orderService.getOrdersByUserId(userId));
	}
}
