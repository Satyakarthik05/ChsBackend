package com.chs.rxhms.customerprofile.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.chs.rxhms.customerprofile.entity.CustomerMaster;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerMaster, Long> {

}
