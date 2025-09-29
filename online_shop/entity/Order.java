package vovchaaa93.online_shop.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import org.aspectj.weaver.ast.Or;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table (name = "orders")
public class Order {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long orderId;

    @NotNull (message = "Требуется ввести покупателя")
    @ManyToOne (fetch = FetchType.LAZY)
    @JoinColumn (name = "customer_id")
    private Customer customer;

    @NotNull (message = "Требуется список продуктов")
    @ManyToMany
    @JoinTable (
            name = "order_products",
            joinColumns = @JoinColumn (name = "order_id"),
            inverseJoinColumns = @JoinColumn (name = "product_id")
    )
    private List<Product> products;

    @NotNull (message = "Требуется ввести дату заказа")
    @Column (name = "order_date", nullable = false)
    private LocalDateTime orderDate;

    @NotBlank (message = "Требуется ввести адрес доставки")
    @Size (min = 2, max = 250, message = "Адрес доставки должен содержать от 10 до 250 символов")
    @Column (name = "shipping_address")
    private String shippingAddress;

    @NotBlank (message = "Требуется ввести полную стоимсть заказа")
    @DecimalMin(value = "0.0", inclusive = false, message = "Полная стоимость заказа должна быть больше 0")
    @Column (name = "total_price", precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @NotBlank (message = "Требуется ввести статус заказа")
    @Pattern(regexp = "ОЖИДАЕТ|ОБРАБАТЫВАЕТСЯ|ОТПРАВЛЕН|ОТМЕНЕН",
            message = "Статусы заказа: ОЖИДАЕТ, ОБРАБАТЫВАЕТСЯ, ОТПРАВЛЕН, ОТМЕНЕН")
    @Column(name = "order_status")
    private String orderStatus;

    public Order() {
    }

    public Order(String shippingAddress) {
        this.orderDate = LocalDateTime.now();
        this.orderStatus = "ОЖИДАЕТ";
        this.products = new ArrayList<>();
        this.totalPrice = BigDecimal.ZERO;
        this.customer = null;
        this.shippingAddress = shippingAddress;
    }


    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }

    public LocalDateTime getOrderDate() {
        return orderDate;
    }

    public void setOrderDate(LocalDateTime orderDate) {
        this.orderDate = orderDate;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(BigDecimal totalPrice) {
        this.totalPrice = totalPrice;
    }

    public String getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(String orderStatus) {
        this.orderStatus = orderStatus;
    }
}
