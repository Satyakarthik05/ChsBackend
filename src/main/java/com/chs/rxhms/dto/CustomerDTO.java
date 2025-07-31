package com.chs.rxhms.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.chs.rxhms.constant.GenderType;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = { "id" })
public class CustomerDTO {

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

}