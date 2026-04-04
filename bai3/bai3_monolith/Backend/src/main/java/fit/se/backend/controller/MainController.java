package fit.se.backend.controller;

import fit.se.backend.model.Order;
import fit.se.backend.model.Payment;
import fit.se.backend.model.Shipping;
import fit.se.backend.repository.OrderRepository;
import fit.se.backend.repository.PaymentRepository;
import fit.se.backend.repository.ShippingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class MainController {

    @Autowired
    private OrderRepository orderRepo;

    @Autowired
    private PaymentRepository paymentRepo;

    @Autowired
    private ShippingRepository shippingRepo;

    // Order
    @PostMapping("/order")
    public String order(@RequestParam String product) {
        Order o = new Order();
        o.setProduct(product);
        Order saved = orderRepo.save(o);

        // Tự động tạo Payment
        Payment p = new Payment();
        p.setOrderId(saved.getId());
        p.setAmount(100.0);
        paymentRepo.save(p);

        // Tự động tạo Shipping
        Shipping s = new Shipping();
        s.setOrderId(saved.getId());
        s.setAddress("HCM");
        shippingRepo.save(s);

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