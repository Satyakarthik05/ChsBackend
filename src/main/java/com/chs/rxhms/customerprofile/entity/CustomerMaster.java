package com.chs.rxhms.customerprofile.entity;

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
public class CustomerMaster implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 3639991558605669851L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
    private String uhid;
    private String firstName;
    private String middleName;
    private String lastName;
    private String username;
    @Enumerated(EnumType.STRING)
	private GenderType gender;
    private LocalDate dob;
    private String mobileNumber;
    private String emailId;
    private Long referredBy;
    private LocalDateTime registeredOn;
    private Long parentId;
}
