package test.json_view.demo.controller.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;
import test.json_view.demo.controller.ProductController;
import test.json_view.demo.data.dto.request.ProductRequestDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;
import test.json_view.demo.service.ProductService;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RestController
@RequiredArgsConstructor
public class ProductControllerImpl implements ProductController {
	
	private final ProductService productService;
	
	@Override
	public ResponseEntity<ProductResponseDto> getProductById(UUID id) {
		return ResponseEntity.status(HttpStatus.OK).body(productService.getProductById(id));
	}
	
	@Override
	public ResponseEntity<ProductResponseDto> createProduct(ProductRequestDto request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(productService.createProduct(request));
	}
	
	@Override
	public ResponseEntity<ProductResponseDto> updateProduct(ProductRequestDto update, UUID id) {
		return ResponseEntity.status(HttpStatus.ACCEPTED).body(productService.updateProduct(id, update));
	}
	
	@Override
	public ResponseEntity<?> deleteProduct(UUID id) {
		productService.deleteProduct(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}
	
	@Override
	public ResponseEntity<List<ProductResponseDto>> getAllProducts() {
		return ResponseEntity.status(HttpStatus.OK).body(productService.getAllProducts());
		
	}
}