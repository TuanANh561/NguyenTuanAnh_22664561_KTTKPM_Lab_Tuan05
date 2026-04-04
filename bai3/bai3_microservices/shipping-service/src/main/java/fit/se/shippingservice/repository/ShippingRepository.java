package fit.se.shippingservice.repository;

import fit.se.shippingservice.model.Shipping;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ShippingRepository extends JpaRepository<Shipping, Integer> {}