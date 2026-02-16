package com.ashokithub.spring.batch.config;

import org.springframework.batch.item.ItemProcessor;

import com.ashokithub.spring.batch.entity.Customer;

public class CustomerProcessor implements ItemProcessor<Customer, Customer>{

	@Override
	public Customer process(Customer customer) throws Exception {
		// TODO Auto-generated method stub
		return customer;
	}

}
