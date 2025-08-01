package com.chs.rxhms.global.service.impl;

import org.chsframework.core.commons.service.impl.GenericServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.chs.rxhms.global.dto.DesignationDTO;
import com.chs.rxhms.global.entity.Designation;
import com.chs.rxhms.global.repository.DesignationRepository;
import com.chs.rxhms.global.service.DesignationService;

@Service("designationService")
public class DesignationServiceImpl extends GenericServiceImpl<DesignationDTO, Designation, Long> implements DesignationService {

	@Autowired
	public DesignationServiceImpl(DesignationRepository designationRepository) {
		super(designationRepository);
	}

}
