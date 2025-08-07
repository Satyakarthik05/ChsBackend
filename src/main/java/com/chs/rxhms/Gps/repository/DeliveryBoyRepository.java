package com.chs.rxhms.Gps.repository;

import com.chs.rxhms.Gps.entity.DeliveryBoy;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DeliveryBoyRepository extends JpaRepository<DeliveryBoy, Long> {
    Optional<DeliveryBoy> findByEmailAndPassword(String email, String password);
    Optional<DeliveryBoy> findByEmail(String email);
    List<DeliveryBoy> findByAvailable(Boolean available);
}