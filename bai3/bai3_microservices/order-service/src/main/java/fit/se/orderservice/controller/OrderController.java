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

    @PostMapping("/order")
    public String createOrder(@RequestParam String product) {
        // 1. Lưu order vào DB
        Order o = new Order();
        o.setProduct(product);
        Order saved = orderRepo.save(o);

        // 2. Publish message lên ActiveMQ
        String message = saved.getId() + ":" + product;
        jmsTemplate.convertAndSend(new ActiveMQTopic("order.created"), message);

        System.out.println("✅ Published to ActiveMQ: " + message);
        return "Order created: #" + saved.getId();
    }

    @GetMapping("/orders")
    public List<Order> getAllOrders() {
        return orderRepo.findAll();
    }

    @DeleteMapping("/order/{id}")
    public String deleteOrder(@PathVariable Integer id) {
        if (orderRepo.existsById(id)) {
            orderRepo.deleteById(id);
            return "Deleted order " + id;
        }
        return "Order not found";
    }
}