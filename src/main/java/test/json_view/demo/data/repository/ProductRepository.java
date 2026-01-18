package test.json_view.demo.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import test.json_view.demo.data.entity.Product;

import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface ProductRepository extends JpaRepository<Product, UUID> {
}
