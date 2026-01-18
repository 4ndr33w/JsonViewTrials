package test.json_view.demo.data.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import test.json_view.demo.data.dto.request.ProductRequestDto;
import test.json_view.demo.data.dto.response.ProductResponseDto;
import test.json_view.demo.data.entity.Product;

/**
 * @author 4ndr33w
 * @version 1.0
 */
@Mapper(
		componentModel = "spring",
		unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface ProductMapper {
	
	Product mapToEntity(ProductRequestDto request);
	
	ProductResponseDto mapToResponse(Product entity);
}