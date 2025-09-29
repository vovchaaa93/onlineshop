package vovchaaa93.online_shop.controllers;

import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vovchaaa93.online_shop.dto.ProductDTO;
import vovchaaa93.online_shop.entity.Product;
import vovchaaa93.online_shop.service.ProductService;

import java.util.List;

@RestController
@RequestMapping ("/api/v1/products")
public class ProductController {

    private final ProductService productService;
    private final ObjectMapper objectMapper;

    public ProductController(ProductService productService, ObjectMapper objectMapper) {
        this.productService = productService;
        this.objectMapper = objectMapper;
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts () {
        List<Product> products = productService.getAllProducts();
        List<ProductDTO> productDTOS = products.stream()
                .map(product -> objectMapper.convertValue(product, ProductDTO.class))
                .toList();
        return ResponseEntity.ok(productDTOS);
    }

    @GetMapping ("/{id}")
    public ResponseEntity<ProductDTO> getProductById (@PathVariable Long id) {
        Product product = productService.getProductById(id);
        return ResponseEntity.ok(objectMapper.convertValue(product, ProductDTO.class));
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct (@Valid @RequestBody Product product) {
        Product newProduct = productService.createProduct(product);
        ProductDTO productDTO = objectMapper.convertValue(newProduct, ProductDTO.class);
        return ResponseEntity.status(HttpStatus.CREATED).body(productDTO);
    }

    @PutMapping ("/{id}")
    public ResponseEntity<ProductDTO> updateProduct (@PathVariable Long id, @Valid @RequestBody Product product) {
        Product updatedProduct = productService.updateProduct(id, product);
        ProductDTO productDTO = objectMapper.convertValue(updatedProduct, ProductDTO.class);
        return ResponseEntity.ok(productDTO);
    }

    public ResponseEntity<Void> deleteProduct (@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }
}
