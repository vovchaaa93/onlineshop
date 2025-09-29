package vovchaaa93.online_shop.dto;

import java.math.BigDecimal;

public record ProductDTO(
        Long productId,
        String productName,
        String description,
        BigDecimal price
) {
}
