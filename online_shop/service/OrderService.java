package vovchaaa93.online_shop.service;

import org.springframework.stereotype.Service;
import vovchaaa93.online_shop.dto.OrderCreateRequestDTO;
import vovchaaa93.online_shop.entity.Customer;
import vovchaaa93.online_shop.entity.Order;
import vovchaaa93.online_shop.entity.Product;
import vovchaaa93.online_shop.exception.OrderNotFoundException;
import vovchaaa93.online_shop.exception.OrdersListNotFoundException;
import vovchaaa93.online_shop.repository.OrderRepository;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final ProductService productService;
    private final CustomerService customerService;

    public OrderService(OrderRepository orderRepository, ProductService productService, CustomerService customerService) {
        this.orderRepository = orderRepository;
        this.productService = productService;
        this.customerService = customerService;
    }

    public List<Order> getAllOrder() {
        List<Order> orders = orderRepository.findAll();
        if (orders.isEmpty()) {
            throw new OrdersListNotFoundException("Список заказов пуст");
        }
        return orders;
    }

    public Order getOrderById(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new OrderNotFoundException("Заказ с id: " + " не найден"));
    }

    public Order createOrder(OrderCreateRequestDTO order) {
        Customer customer = customerService.findCustomersById(order.customerId());
        Order newOrder = new Order(order.shippingAddress());
        newOrder.setCustomer(customer);
        return newOrder;
    }

    public Order updateOrder (Long id, Order order) {
        Order updatedOrder = getOrderById(id);
        List<Product> products = updatedOrder.getProducts();
        updatedOrder.setCustomer(order.getCustomer());
        updatedOrder.setOrderDate(LocalDateTime.now());
        updatedOrder.setTotalPrice(productService.calculateTotalPrice(products));
        updatedOrder.setOrderStatus(order.getOrderStatus());
        updatedOrder.setShippingAddress(order.getShippingAddress());
        updatedOrder.setProducts(order.getProducts());
        return orderRepository.save(updatedOrder);
    }

    public void deleteOrder(Long id) {
        Order order = orderRepository.findById(id)
                        .orElseThrow(() -> new OrderNotFoundException("Заказ с id: " + " не найден"));
        orderRepository.delete(order);
    }
}
