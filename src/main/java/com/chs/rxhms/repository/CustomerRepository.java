package com.chs.rxhms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chs.rxhms.entity.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
