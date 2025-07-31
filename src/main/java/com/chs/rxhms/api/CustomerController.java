package com.chs.rxhms.api;

import org.chsframework.core.commons.api.GenericController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chs.rxhms.dto.CustomerDTO;
import com.chs.rxhms.entity.Customer;
import com.chs.rxhms.service.CustomerService;

@RestController
@RequestMapping("/customer/master")
public class CustomerController extends GenericController<CustomerDTO, Customer, Long, CustomerService> {

	
	
	public CustomerController(CustomerService customerService) {
		super(customerService);
	}
	
	
	
	
}
