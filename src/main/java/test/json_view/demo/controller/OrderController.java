package test.json_view.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import test.json_view.demo.data.dto.request.OrderRequestDto;
import test.json_view.demo.data.dto.response.OrderResponseDto;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RequestMapping("/api/v1/orders")
public interface OrderController {
	
	@PostMapping
	ResponseEntity<OrderResponseDto> createOrder(@RequestBody OrderRequestDto request);
	
	@GetMapping("/{id}")
	ResponseEntity<OrderResponseDto> getOrderById(@PathVariable UUID id);
	
	@GetMapping("/user/{userId}")
	ResponseEntity<List<OrderResponseDto>> getOrdersByUserId(@PathVariable UUID userId);
}