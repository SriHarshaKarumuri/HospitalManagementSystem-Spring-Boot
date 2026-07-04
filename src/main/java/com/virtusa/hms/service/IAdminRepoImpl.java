package com.virtusa.hms.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.virtusa.hms.entity.Appointments;
import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Receiptionist;
import com.virtusa.hms.entity.Rooms;
import com.virtusa.hms.exceptionhandlers.ConflictException;
import com.virtusa.hms.exceptionhandlers.NotFoundException;
import com.virtusa.hms.exceptionhandlers.UnauthorizedException;
import com.virtusa.hms.exceptionhandlers.UniqueException;
import com.virtusa.hms.jwtservices.JwtUtil;
import com.virtusa.hms.repository.AdminRepo;
import com.virtusa.hms.repository.AppointmentsRepo;
import com.virtusa.hms.repository.DoctorRepo;
import com.virtusa.hms.repository.PatientRepo;
import com.virtusa.hms.repository.ReceiptionistRepo;
import com.virtusa.hms.repository.RoomsRepo;

@Service
//@ControllerAdvice
public class IAdminRepoImpl {
	
	@Autowired
	ReceiptionistRepo recrepo;
	@Autowired
	DoctorRepo docrepo;
	@Autowired
	PatientRepo prepo;
	@Autowired
	AppointmentsRepo apprepo;
	@Autowired
	RoomsRepo roomrepo;
	@Autowired
	AdminService userService;
	@Autowired
	JwtUtil jwtTokenUtil;
	@Autowired
    AuthenticationManager authenticationManager;
	@Autowired
    AdminRepo userRepository;
	
	private static final Logger log = LoggerFactory.getLogger(IAdminRepoImpl.class);
	private static String aname="";
	
	public ResponseEntity<String> adminLogin(@RequestParam("email") String email,@RequestParam("pwd") String pwd){
		String message="";
		HttpStatus status = null;
		aname = userRepository.adminLogin(email, pwd);
		if(!aname.isEmpty())
		{
			message="Succesfully Logged as Admin "+aname;
			status= HttpStatus.OK;
		}
		else {
			message="Invalid Credentials";
			status= HttpStatus.BAD_REQUEST;
		}
		return new ResponseEntity<>(message,status);
	}
	
	public List<Receiptionist> showRecs(){
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		List<Receiptionist> li = recrepo.findAll();
		if(li.isEmpty()) {
			log.warn("No Receiptionists Found");
			throw new NotFoundException("No Receiptionists Available ");
		}
		log.info(" admin all receiptionist");
		return li;
	}
	
	public ResponseEntity<String> addRec (@RequestBody Receiptionist rec){
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		if(rec.getEmail()==null || rec.getEmail().isEmpty())
			throw new ConflictException("Required Email");
		try {
			recrepo.save(rec);				
		}
		catch(DataIntegrityViolationException e) {
			throw new UniqueException(e.getMostSpecificCause());
		}
		catch(ConstraintViolationException e) {
			log.error(e.getMessage());
			List<String> errorMessages = e.getConstraintViolations()
					.stream()
					.map(ConstraintViolation::getMessage)
					.collect(Collectors.toList());
					return ResponseEntity.badRequest().body(errorMessages.toString());
		}
		log.info("admin adding a receiptionist");
		return new ResponseEntity<>("Receiptionist Created",HttpStatus.OK);
	}
	
	public Optional<Receiptionist> recInfo(@PathVariable int recid) {
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		Optional<Receiptionist> obj = recrepo.findById(recid);
		if(obj.isEmpty()) {
			log.warn("no results");
			throw new NotFoundException("Details Not Found "+recid);	
		}
		log.info("admin Getting receiptionist by id");
		return obj;
	}
	
	public ResponseEntity<String> delRec(@PathVariable("id")int recid) {
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		try {
			recrepo.deleteById(recid);			//validations
		}
		catch(Exception e) {
			log.warn(e.getMessage());
			return new ResponseEntity<>("Error while deleting receiptionist "+recid,HttpStatus.CONFLICT);
		}
		log.info("admin deleted receiptionist by id");
		return new ResponseEntity<>("Receiptionist Deleted",HttpStatus.OK);
	}
	
	public List<Doctor> showDocs(){
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		List<Doctor> docli = docrepo.findAll();
		if(docli.isEmpty()) {
			log.warn("No Doctors Found");
			throw new NotFoundException("No Doctors Available");
		}
		log.info("admin shows docs");
		return docli;
	}
	
	 //@ExceptionHandler(value = ConstraintViolationException.class)
	public ResponseEntity<String> addDoc (@RequestBody Doctor doc){
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		if(doc.getEmail()==null || doc.getEmail().isEmpty())
			throw new ConflictException("Required Email");
		
			docrepo.save(doc);				
		
		log.info("admin added a doctor");
		return new ResponseEntity<>("Doctor Created",HttpStatus.OK);
	}
	
	public Optional<Doctor> docById(@PathVariable int docid) {
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		Optional<Doctor> obj = docrepo.findById(docid);
		if(!obj.isPresent()) {
			log.warn("no results");
			throw new NotFoundException("No details Found "+docid);
		}
		log.info("admin view a doc by id");
		return docrepo.findById(docid);
	}
	
	public List<Doctor> getDocByProblem(@PathVariable("id") String prob) {
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		// used stream and filter to get doctors with specific department
		List<Doctor> docs = docrepo.findAll().stream().filter(
				p -> p.getDepartment().startsWith(prob)).toList();
		
		//checking the doctors list
		if(docs.isEmpty()) {
			log.warn("No Doctors Found");
			throw new NotFoundException("No Doctors Available for Department "+prob);
		}
		log.warn("no results");
		return docs;
	}
	
	List<Appointments> apposlist;
	int appoid;
	List<Integer> ali = new ArrayList<Integer>();
	
	public String delDoctor(@PathVariable("id")int docid) {
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		Doctor d = new Doctor();
		d.setDocid(docid);
		try {
			List<Integer> appli=apprepo.appList(d);
			log.info("List"+appli.toString());
			if(!appli.isEmpty()) {
				log.info("Appointments Deleted with docid "+docid);
				apprepo.deleteAllById(appli);
			}
			docrepo.deleteById(docid);
			log.info("admin deleted doctor");
		}
		catch(Exception e) {
			log.warn(e.getMessage());
			throw new NotFoundException("No details Found "+docid);
		}
		return "Deleted Doctor : "+docid;
	}
	
	public List<Rooms> rooms(){
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		List<Rooms> rli = roomrepo.findAll();
		if(rli.isEmpty()) {
			log.warn("No Rooms Available");
			throw new NotFoundException("No Rooms Available");
		}
		log.info("admin shows all rooms");
		return rli;
	}
	
	public String addRoom() {
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		try {
			Rooms r = new Rooms();
			r.setStatus("not booked");					//validation
			r.setPid(null);
			roomrepo.save(r);
			log.info("admin added room");
		}
		catch(Exception e) {
			return e.getMessage();
		}
		
		return "Room Created Successfully";
	}
	
	public ResponseEntity<String> delRoom(@PathVariable("id")int roomid) {
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		Optional<Rooms> obj = roomrepo.findById(roomid);
		if(obj.isPresent()) {
			roomrepo.deleteById(roomid);
			log.info("admin deleted room");
			return new ResponseEntity<>("Room Deleted Success "+roomid,HttpStatus.OK);
		}
		log.warn("No room found");
		return new ResponseEntity<>("No Room Found",HttpStatus.NOT_FOUND);
		
	}

	public String logout() {
		if(aname.isEmpty()) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		aname="";
		return "Logged Out";
	}

}
