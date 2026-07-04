package com.virtusa.hms.controller;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.virtusa.hms.email.ForgotPasswordService;
import com.virtusa.hms.entity.Appointments;
import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Patient;
import com.virtusa.hms.entity.Receiptionist;
import com.virtusa.hms.entity.Rooms;
import com.virtusa.hms.exceptionhandlers.NotFoundException;
import com.virtusa.hms.exceptionhandlers.UnauthorizedException;
import com.virtusa.hms.jwtservices.AuthenticationRequest;
import com.virtusa.hms.jwtservices.AuthenticationResponse;
import com.virtusa.hms.jwtservices.JwtUtil;
import com.virtusa.hms.repository.AppointmentsRepo;
import com.virtusa.hms.repository.DoctorRepo;
import com.virtusa.hms.repository.PatientRepo;
import com.virtusa.hms.repository.ReceiptionRepository;
import com.virtusa.hms.repository.ReceiptionistRepo;
import com.virtusa.hms.repository.RoomsRepo;
import com.virtusa.hms.service.IReceiptionistRepoImpl;
import com.virtusa.hms.service.ReceiptionService;

@RestController
@RequestMapping("/rec")
public class ReceiptionController {
	
	@Autowired
	IReceiptionistRepoImpl rec;
	
	//jwt token login
	@PostMapping(value = "/login")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest)throws Exception{
        return rec.createAuthenticationToken(authenticationRequest);
    }
	
	@GetMapping("/info")
	public Optional<Receiptionist> info() {
		return rec.info();
	}
	
	//used map
	@PutMapping("/updateinfo")
	public Optional<Receiptionist> updProfile (@RequestBody Receiptionist reci) {
		return rec.updProfile(reci);
	}
	
	@GetMapping("/doctors")
	public List<Doctor> showDoctors(){
		return rec.showDoctors();
	}
	
	@PostMapping("/doc")
	//used hateoas
	public EntityModel<Doctor> addDoc(@RequestBody Doctor doc) {
		return rec.addDoc(doc);
	}
	
	@GetMapping("/doc/{docid}")
	public Optional<Doctor> getDocById(@PathVariable int docid) {
		return rec.getDocById(docid);
	}
	
	//used stream,filter,toList
	@GetMapping("/docprob/{id}")
	public List<Doctor> getDocByProblem(@PathVariable("id") String prob) {
		return rec.getDocByProblem(prob);
	}
	
	@DeleteMapping("/deldoc/{id}")
	public String delDoctor(@PathVariable("id")int docid) {
		return rec.delDoctor(docid);
	}
	
	@GetMapping("/patients")
	public List<Patient> showPatients(){
		return rec.showPatients();
	}
	
	@PostMapping("/addpatient")
	public EntityModel<Patient> addPatient(@RequestBody Patient pat) {
		return rec.addPatient(pat);
	}
	
	@PutMapping("/updatepat/{id}")
	public Optional<Patient> updPatient (@RequestBody Patient pat,@PathVariable("id") int pid) {
		return rec.updPatient(pat, pid);
	}
	
	@Transactional
	@DeleteMapping("/delpatient/{id}")
	public String delPatient(@PathVariable("id")int patid) {
		return rec.delPatient(patid);
	}
	
	@GetMapping("/rooms")
	public List<Rooms> showRooms(){
		return rec.showRooms();
	}
	
	@GetMapping("/availrooms")
	public List<Rooms> availRooms(){
		return rec.availRooms();
	}
	
	@GetMapping("/bookrooms/{pid}")
	public String bookRooms (@PathVariable("pid") int pid){
		return rec.bookRooms(pid);
	}
	
	//cancel with room id
	@PutMapping("/canroom/{rid}")
	public Optional<Rooms> cancelByRoomId (@RequestBody Rooms room,@PathVariable("rid") int rid) {
		return rec.cancelByRoomId(room, rid);
	}
	
	@GetMapping("/cancelroom/{pid}")
	public Optional<Rooms> canRoomByPid (@PathVariable("pid") int pid){
		return rec.canRoomByPid(pid);
	}
	
	@GetMapping("/showappo")
	public List<Appointments> showAppointments(){
		return rec.showAppointments();
	}
	
	@GetMapping("/penappo")
	public List<Appointments> penAppo(){
		return rec.penAppo();
	}
	
	
	@GetMapping("/bookappo/{pid}")
	public String bookApp(@PathVariable("pid") int pid) {
		return rec.bookApp(pid);
	}
	
	@GetMapping("/appo/{id}")
	public Optional<Appointments> showAppId(@PathVariable("id") Integer id) {
		return rec.showAppId(id);
	}
	
	@DeleteMapping("/delappo/{id}")
	public String delAppoByAid(@PathVariable("id")int appoid) {
		return rec.delAppoByAid(appoid);
	}
	
	//del appo with patid
	//completed refer errors doc
	
	@PostMapping("/forgot")
	public ResponseEntity<String> forgotPassword(@RequestParam("email") String email){
		return rec.forgotPassword(email);
	}
	
	@PostMapping("/validate-otp")
	public ResponseEntity<String> validateOtp(@RequestParam("otp") String otp, @RequestParam("password") String password){
		return rec.validateOtp(otp, password);
	}
	
	@GetMapping("/logout")
	public String logout() {
		return rec.logout();
	}
}