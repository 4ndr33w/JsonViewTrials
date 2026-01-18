package test.json_view.demo.data.dto.request;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public record OrderRequestDto(
		UUID userId,
		List<UUID> productsIds
) {
}