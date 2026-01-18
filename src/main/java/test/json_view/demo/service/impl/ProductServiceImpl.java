package test.json_view.demo.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import test.json_view.demo.data.dto.request.ProductRequestDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;
import test.json_view.demo.data.entity.Product;
import test.json_view.demo.data.mapper.ProductMapper;
import test.json_view.demo.data.repository.ProductRepository;
import test.json_view.demo.exception.businessException.ProductNotFoundException;
import test.json_view.demo.service.ProductService;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
	
	private final ProductRepository productRepository;
	private final ProductMapper productMapper;
	
	@Override
	@Transactional
	public ProductResponseDto createProduct(ProductRequestDto request) {
		Product product = productMapper.mapToEntity(request);
		Product savedProduct = productRepository.save(product);
		
		return productMapper.mapToResponse(savedProduct);
	}
	
	@Override
	@Transactional(readOnly = true)
	public ProductResponseDto getProductById(UUID id) {
		Product existingProduct = productRepository.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found"));
		
		return productMapper.mapToResponse(existingProduct);
	}
	
	@Override
	@Transactional
	public ProductResponseDto updateProduct(UUID id, ProductRequestDto request) {
		return null;
	}
	
	@Override
	@Transactional
	public void deleteProduct(UUID id) {
	
	}
	
	@Override
	@Transactional(readOnly = true)
	public List<ProductResponseDto> getAllProducts() {
		List<Product> products = productRepository.findAll();
		
		return products.stream().map(productMapper::mapToResponse).toList();
	}
}