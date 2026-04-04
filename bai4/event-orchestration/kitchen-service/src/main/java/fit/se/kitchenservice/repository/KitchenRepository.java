package fit.se.kitchenservice.repository;

import fit.se.kitchenservice.model.Kitchen;
import org.springframework.data.jpa.repository.JpaRepository;

public interface KitchenRepository extends JpaRepository<Kitchen, Integer> {}
