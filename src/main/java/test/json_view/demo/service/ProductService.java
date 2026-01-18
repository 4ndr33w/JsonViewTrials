package test.json_view.demo.service;

import test.json_view.demo.data.dto.request.ProductRequestDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface ProductService {
	
	ProductResponseDto createProduct(ProductRequestDto request);
	ProductResponseDto getProductById(UUID id);
	ProductResponseDto updateProduct(UUID id, ProductRequestDto request);
	void deleteProduct(UUID id);
	
	// В идеале корректно было бы сделать Pageable и выдавать товары дозированно
	// чтобы не схватить Out Of Memory, но на это уйдёт больше времени
	List<ProductResponseDto> getAllProducts();
}
