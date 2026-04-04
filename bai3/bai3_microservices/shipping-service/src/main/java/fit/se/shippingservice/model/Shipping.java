package fit.se.shippingservice.model;


import jakarta.persistence.*;
import lombok.*;

@Entity @Table(name = "shipping")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class Shipping {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private Integer orderId;
    private String address;
}