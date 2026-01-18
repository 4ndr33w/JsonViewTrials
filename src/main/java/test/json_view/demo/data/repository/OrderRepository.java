package test.json_view.demo.data.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import test.json_view.demo.data.entity.Order;

import java.util.List;
import java.util.UUID;

/**
 * @author 4ndr33w
 * @version 1.0
 */
public interface OrderRepository extends JpaRepository<Order, UUID> {

	@Query("select o from Order o where o.user.id = :userId")
	List<Order> findByUserId(@Param("userId") UUID userId);
}