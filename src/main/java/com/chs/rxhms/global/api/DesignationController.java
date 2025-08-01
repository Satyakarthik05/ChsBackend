package com.chs.rxhms.global.api;

import org.chsframework.core.commons.api.GenericController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.chs.rxhms.global.dto.DesignationDTO;
import com.chs.rxhms.global.entity.Designation;
import com.chs.rxhms.global.service.DesignationService;

@RestController
@RequestMapping("/designation")
public class DesignationController extends GenericController<DesignationDTO, Designation, Long, DesignationService> {

	
	
	public DesignationController(DesignationService designationService) {
		super(designationService);
	}
	
	
	
	
}
