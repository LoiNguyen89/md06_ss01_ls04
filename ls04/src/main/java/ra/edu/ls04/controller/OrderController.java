package ra.edu.ls04.controller;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ls04.repo.OrderRepository;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderRepository orderRepository;
    @GetMapping("/{id}/status")
    public ResponseEntity<Map<String, String>> getOrderStatus(@PathVariable Long id) {
        return orderRepository.findById(id)
                .map(order -> {
                    Map<String, String> response = new HashMap<>();
                    response.put("orderNumber", order.getOrderNumber());
                    response.put("status", order.getStatus());
                    return ResponseEntity.ok(response);
                })
                .orElseGet(() -> {
                    Map<String, String> error = new HashMap<>();
                    error.put("error", "Order not found");
                    return ResponseEntity.status(404).body(error);
                });
    }

}
