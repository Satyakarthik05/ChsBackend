package com.chs.rxhms.Gps.repository;

import com.chs.rxhms.Gps.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByCustomerId(Long customerId);
    List<Order> findByStatus(String status);
    List<Order> findByDeliveryBoyId(Long deliveryBoyId);
    List<Order> findByDeliveryBoyIdAndStatusIn(Long deliveryBoyId, List<String> statuses);
}