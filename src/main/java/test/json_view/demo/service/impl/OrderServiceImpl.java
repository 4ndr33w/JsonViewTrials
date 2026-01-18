package test.json_view.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import test.json_view.demo.data.dto.request.OrderRequestDto;
import test.json_view.demo.data.dto.response.OrderResponseDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;
import test.json_view.demo.data.entity.Order;
import test.json_view.demo.data.entity.Product;
import test.json_view.demo.data.entity.User;
import test.json_view.demo.data.mapper.OrderMapper;
import test.json_view.demo.data.mapper.ProductMapper;
import test.json_view.demo.data.repository.OrderRepository;
import test.json_view.demo.data.repository.ProductRepository;
import test.json_view.demo.data.repository.UserRepository;
import test.json_view.demo.exception.businessException.OrderNotFoundException;
import test.json_view.demo.service.OrderService;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class OrderServiceImpl implements OrderService {
	
	private final UserRepository userRepository;
	private final ProductRepository productRepository;
	private final OrderRepository orderRepository;
	private final ProductMapper productMapper;
	private final OrderMapper orderMapper;
	
	@Override
	@Transactional
	public OrderResponseDto createOrder(OrderRequestDto request) {
		List<Product> products = productRepository.findAll();
		List<Product> orderProducts = products.stream()
				.filter(product -> request.productsIds().contains(product.getId()))
				.toList();
		List<ProductResponseDto> productResponseDtos = orderProducts.stream().map(productMapper::mapToResponse).toList();
		User user = userRepository.findById(request.userId()).orElseThrow(() -> new OrderNotFoundException("User not found"));
		Order order = orderMapper.mapToEntity(user, orderProducts);
		
		Order savedOrder = orderRepository.save(order);

		return orderMapper.mapToResponse(savedOrder, productResponseDtos);
	}
	
	@Override
	@Transactional(readOnly = true)
	public OrderResponseDto getOrderById(UUID id) {
		Order order = orderRepository.findById(id).orElseThrow(() -> new OrderNotFoundException("Order not found"));
		List<ProductResponseDto> productResponseDtos = order.getProducts().stream().map(productMapper::mapToResponse).toList();
		
		return orderMapper.mapToResponse(order, productResponseDtos);
	}
	
	@Override
	public List<OrderResponseDto> getOrdersByUserId(UUID userId) {
		List<Order> orders = orderRepository.findByUserId(userId);
		

		return orders.stream().map(x -> {
			List<ProductResponseDto> productResponseDtos = x.getProducts().stream().map(productMapper::mapToResponse).toList();
			return orderMapper.mapToResponse(x, productResponseDtos);
		}).toList();
	}
	
	@Override
	public OrderResponseDto updateOrder(OrderRequestDto request, UUID id) {
		return null;
	}
}