package com.chs.rxhms.customerprofile.api;

import org.chsframework.core.commons.api.GenericController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chs.rxhms.customerprofile.dto.CustomerMasterDTO;
import com.chs.rxhms.customerprofile.entity.CustomerMaster;
import com.chs.rxhms.customerprofile.service.CustomerService;

@RestController
@RequestMapping("/customer/master")
public class CustomerController extends GenericController<CustomerMasterDTO, CustomerMaster, Long, CustomerService> {

	
	
	public CustomerController(CustomerService customerService) {
		super(customerService);
	}
	
	
	
	
}
