package fit.se.shippingservice.model;


import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "deliveries")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Delivery {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer orderId;
    private String status;
}