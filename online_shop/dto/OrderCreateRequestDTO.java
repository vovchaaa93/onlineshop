package vovchaaa93.online_shop.dto;

import java.time.LocalDateTime;
import java.util.List;

public record OrderCreateRequestDTO(
        Long customerId,
        String shippingAddress
) {
}
