package com.virtusa.hms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.virtusa.hms.entity.Admin;
import com.virtusa.hms.jwtservices.AdminDetailsImpl;
import com.virtusa.hms.repository.AdminRepo;

@Service

public class AdminService implements UserDetailsService {
	
	@Autowired
	AdminRepo arepo;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		 
		Admin user = arepo.findByAusername(username);

	        return new AdminDetailsImpl(user);
	}

}
