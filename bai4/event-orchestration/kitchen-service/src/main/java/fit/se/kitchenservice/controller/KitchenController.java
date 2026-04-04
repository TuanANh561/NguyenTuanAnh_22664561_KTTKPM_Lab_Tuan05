package fit.se.kitchenservice.controller;

import fit.se.kitchenservice.model.Kitchen;
import fit.se.kitchenservice.repository.KitchenRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class KitchenController {

    @Autowired
    private KitchenRepository kitchenRepo;

    @PostMapping("/kitchen")
    public String prepareFood(@RequestParam Integer orderId) {
        Kitchen k = new Kitchen(null, orderId, "PREPARING");
        kitchenRepo.save(k);
        return "Food ready for order #" + orderId;
    }
}