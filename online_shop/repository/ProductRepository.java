package vovchaaa93.online_shop.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vovchaaa93.online_shop.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
