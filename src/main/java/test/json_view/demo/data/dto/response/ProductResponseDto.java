package test.json_view.demo.data.dto.response;

import java.math.BigDecimal;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record ProductResponseDto(
		UUID id,
		String name,
		BigDecimal price
) {
}