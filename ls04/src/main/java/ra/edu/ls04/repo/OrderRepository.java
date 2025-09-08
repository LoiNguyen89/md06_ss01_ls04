package ra.edu.ls04.repo;


import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.ls04.model.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
