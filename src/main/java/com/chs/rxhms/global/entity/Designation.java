package com.chs.rxhms.global.entity;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Entity
@Getter
@Setter
@ToString()
@EqualsAndHashCode(of = { "id" })
public class Designation implements Serializable {


	
	/**
	 * 
	 */
	private static final long serialVersionUID = -2148782516379615480L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private String code;
	private String title;
	private String description;
	
}
