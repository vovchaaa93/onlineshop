package vovchaaa93.online_shop.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.data.domain.jaxb.SpringDataJaxb;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vovchaaa93.online_shop.dto.OrderCreateRequestDTO;
import vovchaaa93.online_shop.dto.OrderResponseDTO;
import vovchaaa93.online_shop.entity.Order;
import vovchaaa93.online_shop.service.OrderService;
import java.util.List;

@RestController
@RequestMapping ("/api/v1/orders")
public class OrderController {

    private final OrderService orderService;
    private final ObjectMapper objectMapper;

    public OrderController(OrderService orderService, ObjectMapper objectMapper) {
        this.orderService = orderService;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public ResponseEntity<List<OrderResponseDTO>> getAllOrders () {
        List<Order> orders = orderService.getAllOrder();
        List<OrderResponseDTO> responseDTOS = orders.stream()
                .map(order -> objectMapper.convertValue(order, OrderResponseDTO.class))
                .toList();
        return ResponseEntity.ok(responseDTOS);
    }

    @GetMapping ("/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById (@PathVariable Long id) {
        Order order = orderService.getOrderById(id);
        OrderResponseDTO responseDTO = objectMapper.convertValue(order, OrderResponseDTO.class);
        return ResponseEntity.ok(responseDTO);
    }

    @PostMapping
    public ResponseEntity<OrderResponseDTO> createOrder (@RequestBody OrderCreateRequestDTO order) {
        Order newOrder = orderService.createOrder(order);
        OrderResponseDTO responseDTO = objectMapper.convertValue(newOrder, OrderResponseDTO.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(responseDTO);
    }

    @PutMapping ("/{id}")
    public ResponseEntity<OrderResponseDTO> updateOrder (@PathVariable Long id, @RequestBody Order order) {
        Order updatedOrder = orderService.updateOrder(id, order);
        OrderResponseDTO responseDTO = objectMapper.convertValue(updatedOrder, OrderResponseDTO.class);
        return ResponseEntity.ok(responseDTO);
    }

    @DeleteMapping ("/{id}")
    public ResponseEntity<Void> deleteOrder (@PathVariable Long id) {
        orderService.deleteOrder (id);
        return ResponseEntity.noContent().build();
    }
}
