package com.ashokithub.spring.batch.entity;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "CUSTOMER_INFO")
public class Customer {
	@Id
	@Column(name="Index")
	private int id;
	@Column(name="Customer Id")
	private String customerId;
	@Column(name="First Name")
	private String firstName;
	@Column(name="Last Name")
	private String lastName;
	@Column(name="Company")
	private String company;
	@Column(name="City")
	private String city;
	@Column(name="Country")
	private String country;
	@Column(name="Phone1")
	private String phone1;
	@Column(name="Phone2")
	private String phone2;
	@Column(name="Email")
	private String email;
	@Column(name="Subscription Date")
	private Date date;
	@Column(name="Website")
	private String website;
	
	

}
