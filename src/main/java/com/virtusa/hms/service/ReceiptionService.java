package com.virtusa.hms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.virtusa.hms.entity.Receiptionist;
import com.virtusa.hms.jwtservices.RecDetailsImpl;
import com.virtusa.hms.repository.ReceiptionRepository;

@Service

public class ReceiptionService implements UserDetailsService {
	
	@Autowired
	ReceiptionRepository recRepository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 
		Receiptionist user = recRepository.findByRecname(username);

	        return new RecDetailsImpl(user);
	}

}
