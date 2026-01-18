package test.json_view.demo.data.dto.response;

import test.json_view.demo.data.enums.OrderStatus;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record OrderResponseDto(
		UUID id,
		UUID userId,
		List<ProductResponseDto> products,
		BigDecimal totalCosts,
		OrderStatus orderStatus
) {
}