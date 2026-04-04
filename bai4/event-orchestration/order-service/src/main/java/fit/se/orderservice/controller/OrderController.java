package fit.se.orderservice.controller;

import fit.se.orderservice.model.Order;
import fit.se.orderservice.repository.OrderRepository;
import org.apache.activemq.command.ActiveMQTopic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class OrderController {

    @Autowired private OrderRepository orderRepo;
    @Autowired private JmsTemplate jmsTemplate;

    // Function 1: placeOrder
    @PostMapping("/order")
    public String placeOrder(@RequestParam String food) {
        Order o = new Order(null, food, "PENDING");
        Order saved = orderRepo.save(o);

        // Publish event — không cần biết ai xử lý
        jmsTemplate.convertAndSend(
                new ActiveMQTopic("order.created"),
                saved.getId() + ":" + food
        );

        System.out.println("✅ Order placed: #" + saved.getId());
        return "Order placed: #" + saved.getId();
    }

    // Function 5: getOrderStatus
    @GetMapping("/order/{id}/status")
    public String getOrderStatus(@PathVariable Integer id) {
        return orderRepo.findById(id)
                .map(o -> "Order #" + id + " status: " + o.getStatus())
                .orElse("Order not found");
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    // Endpoint riêng cho Orchestrator gọi
    @PostMapping("/order/create")
    public String createForOrchestrator(@RequestParam String food) {
        Order o = new Order(null, food, "PENDING");
        Order saved = orderRepo.save(o);
        return String.valueOf(saved.getId()); // trả về orderId
    }
}