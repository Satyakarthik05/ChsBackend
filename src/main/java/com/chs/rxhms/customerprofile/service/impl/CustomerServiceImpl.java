package com.chs.rxhms.customerprofile.service.impl;

import org.chsframework.core.commons.service.impl.GenericServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chs.rxhms.customerprofile.dto.CustomerMasterDTO;
import com.chs.rxhms.customerprofile.entity.CustomerMaster;
import com.chs.rxhms.customerprofile.repository.CustomerRepository;
import com.chs.rxhms.customerprofile.service.CustomerService;

@Service("customerService")
public class CustomerServiceImpl extends GenericServiceImpl<CustomerMasterDTO, CustomerMaster, Long> implements CustomerService {

	@Autowired
	public CustomerServiceImpl(CustomerRepository customerRepository) {
		super(customerRepository);
	}

}
