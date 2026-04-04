package fit.se.paymentservice.listener;

import fit.se.paymentservice.model.Payment;
import fit.se.paymentservice.repository.PaymentRepository;
import org.apache.activemq.command.ActiveMQTopic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentListener {

    @Autowired private PaymentRepository paymentRepo;
    @Autowired private JmsTemplate jmsTemplate;

    // Function 2: processPayment — lắng nghe order.created
    @JmsListener(destination = "order.created",
            containerFactory = "jmsListenerContainerFactory")
    public void processPayment(String message) {
        System.out.println("💳 Payment received: " + message);

        Integer orderId = Integer.parseInt(message.split(":")[0]);

        Payment p = new Payment(null, orderId, "PAID");
        paymentRepo.save(p);

        System.out.println("✅ Payment done for order #" + orderId);

        // Publish event tiếp theo cho Kitchen
        jmsTemplate.convertAndSend(
                new ActiveMQTopic("payment.success"), message);
    }
}