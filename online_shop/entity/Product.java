package vovchaaa93.online_shop.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

@Entity
@Table (name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    @NotBlank (message = "Требуется ввести название продукта")
    @Size (min = 2, max = 50, message = "Название продукта должно содержать от 2 до 50 сиволов")
    @Column(name = "product_name", nullable = false)
    private String productName;

    @Size (max = 350, message = "Описание должно быть не более 350 символов")
    @Column(name = "description")
    private String description;

    @NotNull (message = "Требуется ввести цену продукта")
    @DecimalMin(value = "0.0", inclusive = false, message = "Цена должна быть больше 0")
    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    @NotNull (message = "Требуется ввести количество продукта на складе")
    @Min (value = 0, message = "Количество не должно быть меньше 0")
    @Column(name = "quantity_in_stock")
    private Integer quantityInStock;

    public Product() {
    }

    public Product(String productName, String description, BigDecimal price, Integer quantityInStock) {
        this.productName = productName;
        this.description = description;
        this.price = price;
        this.quantityInStock = quantityInStock;
    }

    public Long getProductId() {
        return productId;
    }

    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Integer getQuantityInStock() {
        return quantityInStock;
    }

    public void setQuantityInStock(Integer quantityInStock) {
        this.quantityInStock = quantityInStock;
    }
}
