package com.chs.rxhms.Gps.repository;

import com.chs.rxhms.Gps.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface GpsCustomerRepository extends JpaRepository<Customer, Long> {
    Customer findByEmailAndPassword(String email, String password);
    Optional<Customer> findByEmail(String email);
}