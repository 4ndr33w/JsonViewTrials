package test.json_view.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import test.json_view.demo.data.dto.request.ProductRequestDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@RequestMapping("/api/v1/products")
public interface ProductController {
	
	@GetMapping("/{id}")
	ResponseEntity<ProductResponseDto> getProductById(@PathVariable UUID id);
	
	@PostMapping
	ResponseEntity<ProductResponseDto> createProduct(@RequestBody ProductRequestDto request);
	
	@PatchMapping("/{id}")
	ResponseEntity<ProductResponseDto> updateProduct(@RequestBody ProductRequestDto update, @PathVariable UUID id);
	
	@DeleteMapping("/{id}")
	ResponseEntity<?> deleteProduct(@PathVariable UUID id);
	
	@GetMapping
	ResponseEntity<List<ProductResponseDto>> getAllProducts();
}