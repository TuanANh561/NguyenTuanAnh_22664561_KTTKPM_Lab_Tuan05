package fit.se.paymentservice.controller;

import fit.se.paymentservice.model.Payment;
import fit.se.paymentservice.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentController {

    @Autowired private PaymentRepository paymentRepo;

    // Lắng nghe queue "order.created"
    @JmsListener(destination = "order.created")
    public void handleOrder(String message) {
        System.out.println("💳 Payment received message: " + message);

        // Parse message "orderId:product"
        String[] parts = message.split(":");
        Integer orderId = Integer.parseInt(parts[0]);

        // Tạo payment tự động
        Payment p = new Payment();
        p.setOrderId(orderId);
        p.setAmount(100.0);
        paymentRepo.save(p);

        System.out.println("✅ Payment saved for order #" + orderId);
    }
}