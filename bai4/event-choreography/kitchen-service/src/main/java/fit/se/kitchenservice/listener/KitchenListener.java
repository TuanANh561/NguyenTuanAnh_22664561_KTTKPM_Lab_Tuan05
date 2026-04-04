package fit.se.kitchenservice.listener;

import fit.se.kitchenservice.model.Kitchen;
import fit.se.kitchenservice.repository.KitchenRepository;
import org.apache.activemq.command.ActiveMQTopic;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component
public class KitchenListener {

    @Autowired
    private KitchenRepository kitchenRepo;
    @Autowired private JmsTemplate jmsTemplate;

    // Function 3: prepareFood — lắng nghe payment.success
    @JmsListener(destination = "payment.success",
            containerFactory = "jmsListenerContainerFactory")
    public void prepareFood(String message) {
        System.out.println("🍳 Kitchen cooking: " + message);

        Integer orderId = Integer.parseInt(message.split(":")[0]);

        Kitchen k = new Kitchen(null, orderId, "PREPARING");
        kitchenRepo.save(k);

        System.out.println("✅ Food ready for order #" + orderId);

        // Publish event tiếp theo cho Delivery
        jmsTemplate.convertAndSend(
                new ActiveMQTopic("food.ready"), message);
    }
}