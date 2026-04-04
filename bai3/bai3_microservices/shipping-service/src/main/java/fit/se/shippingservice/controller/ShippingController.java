package fit.se.shippingservice.controller;

import fit.se.shippingservice.model.Shipping;
import fit.se.shippingservice.repository.ShippingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class ShippingController {

    @Autowired private ShippingRepository shippingRepo;

    @JmsListener(destination = "order.created")
    public void handleOrder(String message) {
        System.out.println("🚚 Shipping received message: " + message);

        String[] parts = message.split(":");
        Integer orderId = Integer.parseInt(parts[0]);

        Shipping s = new Shipping();
        s.setOrderId(orderId);
        s.setAddress("HCM");
        shippingRepo.save(s);

        System.out.println("✅ Shipping saved for order #" + orderId);
    }
}