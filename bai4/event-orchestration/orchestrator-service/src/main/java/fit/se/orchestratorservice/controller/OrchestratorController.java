package fit.se.orchestratorservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.LinkedHashMap;
import java.util.Map;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class OrchestratorController {

    @Autowired private RestTemplate restTemplate;

    private static final String ORDER_URL    = "http://localhost:8081/api";
    private static final String PAYMENT_URL  = "http://localhost:8082/api";
    private static final String KITCHEN_URL  = "http://localhost:8083/api";
    private static final String DELIVERY_URL = "http://localhost:8084/api";

    // Function 1: placeOrder — điều phối toàn bộ workflow
    @PostMapping("/place-order")
    public Map<String, String> placeOrder(@RequestParam String food) {
        Map<String, String> result = new LinkedHashMap<>();

        System.out.println("🎯 Orchestrator bắt đầu workflow: " + food);

        // Bước 1 — Tạo Order
        String orderId = restTemplate.postForObject(
                ORDER_URL + "/order/create?food=" + food,
                null, String.class
        );
        result.put("step1_order", "Order #" + orderId + " created");
        System.out.println("✅ Step 1 Order: #" + orderId);

        // Bước 2 — Payment
        String payResult = restTemplate.postForObject(
                PAYMENT_URL + "/payment?orderId=" + orderId,
                null, String.class
        );
        result.put("step2_payment", payResult);
        System.out.println("✅ Step 2 Payment: " + payResult);

        // Bước 3 — Kitchen
        String kitResult = restTemplate.postForObject(
                KITCHEN_URL + "/kitchen?orderId=" + orderId,
                null, String.class
        );
        result.put("step3_kitchen", kitResult);
        System.out.println("✅ Step 3 Kitchen: " + kitResult);

        // Bước 4 — Delivery
        String delResult = restTemplate.postForObject(
                DELIVERY_URL + "/delivery?orderId=" + orderId,
                null, String.class
        );
        result.put("step4_delivery", delResult);
        System.out.println("✅ Step 4 Delivery: " + delResult);

        result.put("status", "WORKFLOW_COMPLETE");
        System.out.println("🏁 Workflow hoàn tất cho order #" + orderId);

        return result;
    }

    // Function 5: getOrderStatus
    @GetMapping("/orders")
    public Object getAllOrders() {
        return restTemplate.getForObject(
                ORDER_URL + "/orders", Object.class
        );
    }

    @DeleteMapping("/order/{id}")
    public String deleteOrder(@PathVariable Integer id) {
        restTemplate.delete(ORDER_URL + "/order/" + id);
        return "Deleted order #" + id;
    }
}