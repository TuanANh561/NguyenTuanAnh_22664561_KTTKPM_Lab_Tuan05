package fit.se.paymentservice.controller;

import fit.se.paymentservice.model.Payment;
import fit.se.paymentservice.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepo;

    @PostMapping("/payment")
    public String processPayment(@RequestParam Integer orderId) {
        Payment p = new Payment(null, orderId, "PAID");
        paymentRepo.save(p);
        return "Payment done for order #" + orderId;
    }
}