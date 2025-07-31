package com.chs.rxhms.service.impl;

import org.chsframework.core.commons.service.impl.GenericServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chs.rxhms.dto.CustomerDTO;
import com.chs.rxhms.entity.Customer;
import com.chs.rxhms.repository.CustomerRepository;
import com.chs.rxhms.service.CustomerService;

@Service("customerService")
public class CustomerServiceImpl extends GenericServiceImpl<CustomerDTO, Customer, Long> implements CustomerService {

	@Autowired
	public CustomerServiceImpl(CustomerRepository customerRepository) {
		super(customerRepository);
	}

}
