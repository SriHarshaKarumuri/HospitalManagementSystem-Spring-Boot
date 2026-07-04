package com.virtusa.hms.service;

import static org.springframework.hateoas.server.mvc.WebMvcLinkBuilder.methodOn;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.validation.ConstraintViolation;
import javax.validation.ConstraintViolationException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.hateoas.EntityModel;
import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import com.virtusa.hms.controller.AdminController;
import com.virtusa.hms.controller.DoctorController;
import com.virtusa.hms.controller.ReceiptionController;
import com.virtusa.hms.email.ForgotPasswordService;
import com.virtusa.hms.entity.Appointments;
import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Patient;
import com.virtusa.hms.entity.Receiptionist;
import com.virtusa.hms.entity.Rooms;
import com.virtusa.hms.exceptionhandlers.ConflictException;
import com.virtusa.hms.exceptionhandlers.NotFoundException;
import com.virtusa.hms.exceptionhandlers.UnauthorizedException;
import com.virtusa.hms.exceptionhandlers.UniqueException;
import com.virtusa.hms.jwtservices.AuthenticationRequest;
import com.virtusa.hms.jwtservices.AuthenticationResponse;
import com.virtusa.hms.jwtservices.JwtUtil;
import com.virtusa.hms.repository.AppointmentsRepo;
import com.virtusa.hms.repository.DoctorRepo;
import com.virtusa.hms.repository.PatientRepo;
import com.virtusa.hms.repository.ReceiptionRepository;
import com.virtusa.hms.repository.ReceiptionistRepo;
import com.virtusa.hms.repository.RoomsRepo;

@Service
public class IReceiptionistRepoImpl {
	
	private static final Logger log = LoggerFactory.getLogger(ReceiptionController.class);

	@Autowired
	ReceiptionistRepo recrepo;
	@Autowired
	DoctorRepo docrepo;
	@Autowired
	PatientRepo prepo;
	@Autowired
	RoomsRepo roomrepo;
	@Autowired
	AppointmentsRepo apprepo;
	@Autowired
	ForgotPasswordService forgotPasswordService;
	@Autowired
	ReceiptionService userService;
	@Autowired
	JwtUtil jwtTokenUtil;
	@Autowired
    AuthenticationManager authenticationManager;
	@Autowired
    ReceiptionRepository userRepository;
	
	public int recid=0;       
	
	 public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest)throws Exception{
	        try {
	            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(), authenticationRequest.getPassword()));
	        } catch (BadCredentialsException e) {
	            throw new Exception("Incorrect username or password ");
	        }
	        
	        final UserDetails userDetails = userService.loadUserByUsername(authenticationRequest.getUsername());
	        final String jwt = jwtTokenUtil.generateToken(userDetails);
	        log.info("Requested for Receiption JWT token");
	        List<Integer> li =recrepo.checkLogin(authenticationRequest.getUsername(),authenticationRequest.getPassword());
	        recid=li.get(0);
	        return ResponseEntity.ok(new AuthenticationResponse(jwt));
	       
	    }
	 
	 public Optional<Receiptionist> info() {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			Optional<Receiptionist> obj = recrepo.findById(recid);
			if(!obj.isPresent()) {
				log.warn("Receiptionist Not Found");
				throw new NotFoundException("Receiptionist Not Found");
			}
			log.info("Receiptionist Info");
			return obj;
		}
	 
	 public Optional<Receiptionist> updProfile (@RequestBody Receiptionist rec) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}

			log.info("Updated Receiptionist");
			
			Optional<Receiptionist> obj2 = recrepo.findById(recid).map(receiptionist -> {
				
				receiptionist.setAddress(rec.getAddress());
				receiptionist.setMobno(rec.getMobno());
				receiptionist.setPwd(rec.getPwd());
				receiptionist.setRecname(rec.getRecname());	
				if(rec.getEmail()==null || rec.getEmail().isEmpty())
					receiptionist.setEmail(receiptionist.getEmail());
				else
					receiptionist.setEmail(rec.getEmail());
				
				return recrepo.save(receiptionist);
			});	
			
			return obj2;
		}
	 
	 public List<Doctor> showDoctors(){
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			List<Doctor> docli = docrepo.findAll();
			if(docli.isEmpty()) {
				log.warn("Doctors Not Found");
				throw new NotFoundException("Doctors Not Found");
			}
			log.info("Show all doctors");
			return docrepo.findAll();
		}
	 
	 public EntityModel<Doctor> addDoc(@RequestBody Doctor doc) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			if(doc.getEmail()==null || doc.getEmail().isEmpty())
				throw new ConflictException("Email is Mandatory");
			EntityModel<Doctor> entityModel = EntityModel.of(docrepo.save(doc));
			Link link = WebMvcLinkBuilder.linkTo(
					methodOn(ReceiptionController.class).showDoctors()).withRel("doctors");
			entityModel.add(link);
			log.info("Doctor Created");

			return entityModel;
		}
	 
	 public Optional<Doctor> getDocById(@PathVariable int docid) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			Optional<Doctor> obj = docrepo.findById(docid);
			if(!obj.isPresent()) {
				log.warn("No Doc Found");
				throw new NotFoundException("Doc Not Found");
			}
			log.info("Doc Details");
			return docrepo.findById(docid);
		}
	 
	 public List<Doctor> getDocByProblem(@PathVariable("id") String prob) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			List<Doctor> docli = docrepo.findAll().stream().filter(
					d -> d.getDepartment().startsWith(prob)).toList();
			if(docli.isEmpty()) {
				log.warn("No Doc Found");
				throw new NotFoundException("No Doctors Availble for : "+prob);
			}
			return docli;
		}
	 
	 	public List<Appointments> apposlist;
		public List<Appointments> appli;
		public int appoid;
		public List<Integer> ali = new ArrayList<Integer>();
		
		public String delDoctor(@PathVariable("id")int docid) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
				Doctor d = new Doctor();
				d.setDocid(docid);
				appli=apprepo.appointments(d);
				
				for(int i=0;i<appli.size();i++) {
					appoid = appli.get(0).getApid();
					ali.add(appoid);
				}
				
				if(!ali.isEmpty()) {
					for(int i=0;i<ali.size();i++) {
						try {
							Optional<Appointments> obj = apprepo.findById(ali.get(i));
							obj.get().setDocid(null);
							apprepo.deleteById(ali.get(i));				
							log.info("Appointment deleted");
						}
						catch(Exception e) {
							log.warn(e.getMessage());
						}
					}
				}
				try {
					docrepo.deleteById(docid);
				}
				catch(Exception e) {
					log.warn(e.getMessage());
					return "No Doctor Found with ID "+docid;
				}
				log.info("rec deleted doctor");
				return "Deleted Doctor : "+docid;
			}
		
		
		public List<Patient> showPatients(){
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			List<Patient> li = prepo.findAll();
			if(li.isEmpty()) {
				log.warn("No Patients Found");
				throw new NotFoundException("No Patients Found");
			}
			log.info("All Patients");
			return li;
		}
		
		
		public EntityModel<Patient> addPatient(@RequestBody Patient pat) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			
			EntityModel<Patient> entityModel = EntityModel.of(prepo.save(pat));
			Link link = WebMvcLinkBuilder.linkTo(
					methodOn(ReceiptionController.class).showPatients()).withRel("patients");
			entityModel.add(link);
			log.info("Patient Created");
			return entityModel;
		}
		
		
		public Optional<Patient> updPatient (@RequestBody Patient pat,@PathVariable("id") int pid) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			Optional<Patient> obj = prepo.findById(pid);
			if(!obj.isPresent()) {
				log.warn("Patient Not Found");
				throw new NotFoundException("Patient Not Found with ID "+pid);
			}

			Optional<Patient> obj2 = prepo.findById(pid).map(patient -> {
				patient.setPname(pat.getPname());
				patient.setMobno(pat.getMobno());
				patient.setProblem(pat.getProblem());
				return prepo.save(patient);
			});
			
			return obj2;
		}
		
		//@Transactional
		public String delPatient(@PathVariable("id")int patid) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			try {
				Patient p = new Patient();
				p.setPid(patid);
				List<Integer> apli;
				apli = apprepo.appoByPat(p); 						
				
				if(!apli.isEmpty()) {
					for(int i=0;i<apli.size();i++) {
						
						Optional<Appointments> obj = apprepo.findById(apli.get(i));
						obj.get().setDocid(null);
						obj.get().setPid(null);
						apprepo.deleteById(apli.get(i));
					}
				}
				log.info("Appointment Deleted");
				
				List<Integer> roomli;
				roomli = roomrepo.getRoomByPid(p);
				if(!roomli.isEmpty()) {
					for(int i=0;i<roomli.size();i++) {
						
						roomrepo.roomUpdByRid(roomli.get(i));
					}
				}
				log.info("Room Deleted");
			}
			catch(Exception e) {
				return e.getMessage();
			}
															
			Optional<Patient> obj = prepo.findById(patid);
			if(!obj.isPresent()) {
				throw new NotFoundException("id :"+patid);
			}
			prepo.deleteById(patid);
			log.info( "Patient Deleted Successfully "+patid);
			return "Patient Deleted Successfully "+patid;
		}
		
	
		public List<Rooms> showRooms(){
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			
			List<Rooms> li = roomrepo.findAll();   
			if(li.isEmpty()) {
				log.warn("No Rooms Found");
				throw new NotFoundException("No rooms Found");
			}
			log.info("shows all rooms");
			return li;
		}
		
	
		public List<Rooms> availRooms(){
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			List<Rooms>	obj = roomrepo.findAll().stream().filter(
					r -> r.getStatus().equals("not booked")).toList();
			
			if(obj.isEmpty()) {
				log.warn("No Rooms available");
				throw new NotFoundException("No rooms FOund");
			}
			log.info("Rooms are");
			return obj;
		}
		
		
		public String bookRooms (@PathVariable("pid") int pid){
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			List<Rooms>	obj = roomrepo.findAll().stream().filter(
					r -> r.getStatus().equals("not booked")).toList();
			Optional<Patient> pobj = prepo.findById(pid);
			if(obj.isEmpty()) {
				log.warn("No Rooms Available");
				throw new NotFoundException("No Rooms Available");
			}
			else if(pobj.isEmpty()) {
				log.warn("No Patient Found to Book a Room");
				throw new NotFoundException("No Patient Found to Book a Room");
			}
			
			Patient p = pobj.get();
			
			Patient pa = new Patient();
			pa.setPid(pid);
			
			List<Integer> count = roomrepo.getRoomByPid(pa);
			if(!count.isEmpty()) {
				log.warn("Patient has a booking aldready");
				throw new NotFoundException("Patient has a booking aldready");
			}
			
			Optional<Rooms> robj= roomrepo.findById(obj.get(0).getRoomid()).map(rooms -> {
				rooms.setStatus("booked");							
				rooms.setPid(p);
				return roomrepo.save(rooms);
			});
			if(robj.isEmpty()) {
				log.info("Error in Room Booking");
				return "Error in Room Booking";
			}
			log.info("Room Booked");
			return "Room Booked Success";
			
		}
		
		
		public Optional<Rooms> cancelByRoomId (@RequestBody Rooms room,@PathVariable("rid") int rid) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			Optional<Rooms> obj = roomrepo.findById(rid);
			if(!obj.isPresent()) {
				log.warn("No Room Found");
				throw new NotFoundException("Error in Room Cancelling "+rid);
			}
			return roomrepo.findById(rid).map(rooms -> {
				rooms.setStatus("not booked");
				rooms.setPid(null);	
				log.info("Room Cancelled");
				return roomrepo.save(rooms);
			});
			
		}
		
	
		public Optional<Rooms> canRoomByPid (@PathVariable("pid") int pid){
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			Patient p = new Patient();
			p.setPid(pid);
			List<Integer> roomid = roomrepo.getRoomByPid(p);
			if(roomid.isEmpty()) {
				log.warn("No Room Booking Found with Patient : "+pid);
				throw new NotFoundException("No Room Booking Found with Patient : "+pid);
			}
			
			return roomrepo.findById(roomid.get(0)).map(rooms -> {
				rooms.setStatus("not booked");							
				rooms.setPid(null);
				log.info("Room Cancelled");					
				return roomrepo.save(rooms);
			});
			
		}
		
		
	
		public List<Appointments> showAppointments(){
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			log.info("all appointments");
			List<Appointments> li = apprepo.findAll();
			if(li.isEmpty())
				throw new NotFoundException("No appointments");
			return li;
		}
		
		
	
		public List<Appointments> penAppo(){
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			log.info("Pending Appointments");
			List<Appointments> li = apprepo.pendAppo();
			if(li.isEmpty())
				throw new NotFoundException("No Pending Appointments");
			return li;
		}
		
		
		
		public String bookApp(@PathVariable("pid") int pid) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			Optional<Patient> obj = prepo.findById(pid);
			if(obj.isEmpty()) {
				throw new NotFoundException("No Patient Details Found with ID "+pid);
			}
			try {
				Patient p = obj.get();
				p.getPid();
				Appointments a = new Appointments();
				a.setPid(p);
				a.setProblem(p.getProblem());
				a.setPname(p.getPname());
				apprepo.save(a);
				log.info("Appointment Created");
			}
			catch(Exception e) {
				log.warn(e.getMessage());
				return "Error in Appointment Registration";
			}
			return "Appointment Registered";

		}
		
	
		public Optional<Appointments> showAppId(@PathVariable("id") Integer id) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			Optional<Appointments> obj = apprepo.findById(id);
			if(!obj.isPresent()) {
				log.warn("appointment details not found");
				throw new NotFoundException("Appointment Details NotFound : "+id);
			}
			log.info("Appointment details are :");
			return apprepo.findById(id);
		}
		
		
		public String delAppoByAid(@PathVariable("id")int appoid) {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			Optional<Appointments> obj = apprepo.findById(appoid);
			if(!obj.isPresent()) {
				throw new NotFoundException("Appointment Details NotFound : "+appoid);				
			}
			obj.get().setDocid(null);
			apprepo.deleteById(appoid);
			return "Appointment "+appoid+" Cancelled Successfully";
		}
		
		public ResponseEntity<String> forgotPassword(@RequestParam("email") String email){
			this.forgotPasswordService.forgotPasswordRec(email);
			return new ResponseEntity<>("OTP sent to the registered Email Id", HttpStatus.OK);
		}
		
		
		public ResponseEntity<String> validateOtp(@RequestParam("otp") String otp, @RequestParam("password") String password){
			this.forgotPasswordService.validateOtpRec(otp, password);
			return new ResponseEntity<>("Password changed successfully", HttpStatus.OK);
		}
		
		public String logout() {
			if(recid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need rec Login");
			}
			recid=0;
			log.info("Loggged Out");
			return "Logged Out Success";
		}
}

