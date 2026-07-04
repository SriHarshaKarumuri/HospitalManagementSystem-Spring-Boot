package com.virtusa.hms.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.virtusa.hms.entity.Appointments;
import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Patient;
import com.virtusa.hms.jwtservices.AuthenticationRequest;
import com.virtusa.hms.service.IDoctorRepoImpl;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
	
	@Autowired
	IDoctorRepoImpl doc;
	
	//jwt authentication request
	//ResponseEntity<?>
	@PostMapping(value = "/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest)throws Exception{
		return doc.createAuthenticationToken(authenticationRequest);
    }
	
	// gets doctor info by using login session
	@GetMapping("/info")
	public Doctor info() {
		return doc.info();
	}
	
	//updates the info of the doctor
	@PutMapping("/updateinfo")
	public Optional<Doctor> updProfile (@RequestBody Doctor docs) {
		return doc.updProfile(docs);
	}
	
	// List Out all the Patients who are related to this doctor			
	@GetMapping("/showpat")
	public List<Patient> patList(){
		return doc.patList();
	}
	
	//List Out all The Appointments related to Doctor's ID
	@GetMapping("/showappo")
	public List<Integer> appList(){
		return doc.appList();
	}
	
	//List Out all The Appointments related to Doctor's Problem
	// ListIterator Streams and Filters
	@GetMapping("/penappo")
	public List<Appointments> myAppoList(){
		return doc.myAppoList();
	}
	
//	@Transactional
	@GetMapping("/acceptappo/{apid}")
	public String acceptAppo(@PathVariable int apid) {
		return doc.acceptAppo(apid);
	}
	
//	@ExceptionHandler({AccessDeniedException.class})
	@DeleteMapping("/closeappo/{id}")
	public ResponseEntity<String> delAppo(@PathVariable("id")int appoid) {
		return doc.delAppo(appoid);				
	}
	
	//completed refer error doc
	//test case like accept appo and edit patient details and doc details make sure to effect in appobookings
	
	@PostMapping("/forgot")
	public ResponseEntity<String> forgotPassword(@RequestParam("email") String email){
		return doc.forgotPassword(email);
	}
	
	@PostMapping("/validate-otp")
	public ResponseEntity<String> validateOtp(@RequestParam("otp") String otp, @RequestParam("password") String password){
		return doc.validateOtp(otp, password);
	}
	
	@GetMapping("/logout")
	public String logout() {
		return doc.logout();
	}
	
}
