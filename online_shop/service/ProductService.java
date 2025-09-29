package vovchaaa93.online_shop.service;

import jakarta.validation.Valid;
import org.springframework.stereotype.Service;
import vovchaaa93.online_shop.dto.OrderCreateRequestDTO;
import vovchaaa93.online_shop.entity.Product;
import vovchaaa93.online_shop.exception.ProductExistException;
import vovchaaa93.online_shop.exception.ProductListNotFoundException;
import vovchaaa93.online_shop.exception.ProductNotFoundException;
import vovchaaa93.online_shop.repository.ProductRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }


    public List<Product> getAllProducts() {
        List<Product> products = productRepository.findAll();
        if (products.isEmpty()) {
            throw new ProductListNotFoundException("Список продуктов пуст");
        }
        return products;
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("Не найден продукт с id: " + id));
    }

    public Product createProduct(Product product) {
        if (productRepository.existsById(product.getProductId())) {
            throw new ProductExistException("Продукт с id: " + " уже существует");
        }
        Product newProduct = new Product(
                product.getProductName(),
                product.getDescription(),
                product.getPrice(),
                product.getQuantityInStock()
        );
        return productRepository.save(newProduct);
    }

    public Product updateProduct(Long id, @Valid Product product) {
        Product updatedProduct = getProductById(id);
        updatedProduct.setProductName(product.getProductName());
        updatedProduct.setDescription(product.getDescription());
        updatedProduct.setPrice(product.getPrice());
        updatedProduct.setQuantityInStock(product.getQuantityInStock());
        return productRepository.save(updatedProduct);
    }

    public void deleteProduct(Long id) {
        Product product = getProductById(id);
        productRepository.delete(product);
    }

    public BigDecimal calculateTotalPrice (List<Product> products) {
        BigDecimal totalPrice = BigDecimal.ZERO;
        if (!products.isEmpty()) {
            for (Product product : products) {
                BigDecimal price = product.getPrice();
                totalPrice.add(price);
            }
        }
        return totalPrice;
    }
}
