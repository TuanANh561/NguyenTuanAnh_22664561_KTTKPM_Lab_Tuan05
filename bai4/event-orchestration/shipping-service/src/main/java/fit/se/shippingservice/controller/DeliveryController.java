package fit.se.shippingservice.controller;

import fit.se.shippingservice.model.Delivery;
import fit.se.shippingservice.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class DeliveryController {

    @Autowired
    private DeliveryRepository deliveryRepo;

    @PostMapping("/delivery")
    public String deliver(@RequestParam Integer orderId) {
        Delivery d = new Delivery(null, orderId, "DELIVERING");
        deliveryRepo.save(d);
        return "Delivering order #" + orderId;
    }
}