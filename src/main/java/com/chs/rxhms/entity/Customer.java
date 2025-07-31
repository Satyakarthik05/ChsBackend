package com.chs.rxhms.entity;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.chs.rxhms.constant.GenderType;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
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
public class Customer implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -2796331147366420744L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String firstName;
	private String middleName;
	private String lastName;
	private String username;
	@Enumerated(EnumType.STRING)
	private GenderType gender;
	private LocalDate dob;
	private Integer anniversary;
	private String mobileNumber;
	private String emailId;
	private Long referredBy;
	private String prefLang;
	private LocalDateTime registeredOn;
	private String currency;

	public String getFullName() {
		return this.firstName + ' ' + this.lastName;
	}

}
