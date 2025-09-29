package vovchaaa93.online_shop.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
public record OrderResponseDTO(
        Long orderId,
        LocalDateTime orderDate,
        String shippingAddress,
        BigDecimal totalPrice,
        String orderStatus
) {
}
