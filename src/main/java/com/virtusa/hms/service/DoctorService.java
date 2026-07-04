package com.virtusa.hms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.jwtservices.DocDetailsImpl;
import com.virtusa.hms.repository.DoctorRepository;

@Service

public class DoctorService implements UserDetailsService{
	
	@Autowired
	DoctorRepository docRepository;

	@Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {

      Doctor user = docRepository.findByDocname(username);

        return new DocDetailsImpl(user);
    }
}
