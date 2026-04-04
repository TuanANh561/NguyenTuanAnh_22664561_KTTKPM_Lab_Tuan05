package fit.se.shippingservice.listener;

import fit.se.shippingservice.model.Delivery;
import fit.se.shippingservice.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class DeliveryListener {

    @Autowired
    private DeliveryRepository deliveryRepo;

    // Function 4: deliverOrder — lắng nghe food.ready
    @JmsListener(destination = "food.ready",
            containerFactory = "jmsListenerContainerFactory")
    public void deliverOrder(String message) {
        System.out.println("🚗 Delivery started: " + message);

        Integer orderId = Integer.parseInt(message.split(":")[0]);

        Delivery d = new Delivery(null, orderId, "DELIVERING");
        deliveryRepo.save(d);

        System.out.println("✅ Delivered order #" + orderId);
    }
}