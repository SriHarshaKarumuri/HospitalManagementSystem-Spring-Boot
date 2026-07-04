package com.virtusa.hms.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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

import com.virtusa.hms.email.ForgotPasswordService;
import com.virtusa.hms.entity.Appointments;
import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Patient;
import com.virtusa.hms.exceptionhandlers.ConflictException;
import com.virtusa.hms.exceptionhandlers.NotFoundException;
import com.virtusa.hms.exceptionhandlers.UnauthorizedException;
import com.virtusa.hms.jwtservices.AuthenticationRequest;
import com.virtusa.hms.jwtservices.AuthenticationResponse;
import com.virtusa.hms.jwtservices.JwtUtil;
import com.virtusa.hms.repository.AppointmentsRepo;
import com.virtusa.hms.repository.DoctorRepo;
import com.virtusa.hms.repository.DoctorRepository;
import com.virtusa.hms.repository.PatientRepo;

@Service
public class IDoctorRepoImpl {
	
	@Autowired
	DoctorRepo docrepo;
	@Autowired
	PatientRepo prepo;
	@Autowired
	AppointmentsRepo apprepo;
	@Autowired
	DoctorService userService;
	@Autowired
	JwtUtil jwtTokenUtil;
	@Autowired
    AuthenticationManager authenticationManager;
	@Autowired
    DoctorRepository userRepository;
	@Autowired
	ForgotPasswordService forgotPasswordService;
	Date date = new Date();
	
	private static final Logger log = LoggerFactory.getLogger(IDoctorRepoImpl.class);
	
	int docid=0;
	String problem="";
	List<Integer> allappList = new ArrayList<>();
	List<Integer> applist = new ArrayList<>();
	Doctor d = new Doctor();
	
	 public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest)throws Exception{
			final UserDetails userDetails;
			final String jwt;
			try {
	            authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(authenticationRequest.getUsername(), authenticationRequest.getPassword()));
		        userDetails = userService.loadUserByUsername(authenticationRequest.getUsername());
		        jwt = jwtTokenUtil.generateToken(userDetails);
		        List<Integer> li =docrepo.checkLogin(authenticationRequest.getUsername(),authenticationRequest.getPassword());
		        docid=li.get(0);
				problem=docrepo.getProByDocId(docid);
				allappList=apprepo.showAppoByProb(problem);
				d.setDocid(docid);
				applist=apprepo.appList(d);																	
				li.clear();
		        log.info("Requested for Doctor JWT token");
	        }
	        catch (BadCredentialsException e) {
	        	System.out.println(e);
	            throw new BadCredentialsException("Incorrect username or password ");
	        }
	        return ResponseEntity.ok(new AuthenticationResponse(jwt));
	    }
	 
	 
	 public Doctor info() {
			if(docid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			return docrepo.findById(docid).orElseThrow(
					() -> new NotFoundException("No Doctor Found with ID "+docid));
		}
	 
	 
	 public Optional<Doctor> updProfile (@RequestBody Doctor doc) {
			if(docid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			
			
			log.info("Doc Info updated");	
			return docrepo.findById(docid).map(doctor -> {
				doctor.setDepartment(doc.getDepartment());
				doctor.setDocname(doc.getDocname());
				doctor.setMobno(doc.getMobno());
				doctor.setPwd(doc.getPwd());
				if(doc.getEmail()==null || doc.getEmail().isEmpty())
					doctor.setEmail(doctor.getEmail());
				else
					doctor.setEmail(doc.getEmail());
				return docrepo.save(doctor);
			});
		}
	 
	 public List<Patient> patList(){
			if(docid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			List<Patient> pli = prepo.findAll().stream().filter(patient -> 
			patient.getProblem().equals(problem)).toList();
			if(pli.isEmpty()) {
				log.warn("No Patients Available");
				throw new NotFoundException("No Patients Found with problem "+problem);
			}
			log.info("Patient Details");
			return pli;
		}
	 
	 public List<Integer> appList(){
			if(docid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
			
			applist = apprepo.appList(d);
			if(applist.isEmpty()) {
				log.warn("No Appointments Available");
				throw new NotFoundException("No Appointments Available");
			}
			log.info("Appointment Details");
			return applist;
		}
	 
	 public List<Appointments> myAppoList(){
			if(docid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
		List<Appointments> apposlist = apprepo.findAll().stream().filter(
					a -> a.getProblem().equals(problem)).toList();
			
			if(apposlist.isEmpty()) {
				log.warn("No Appointments Available");
				throw new NotFoundException("No Appointments Available");
			}
			ListIterator<Appointments> itr = apposlist.listIterator();
			while(itr.hasNext()) {
				allappList.add(itr.next().getApid());
			}
			log.info("Appointment Details");
			return apposlist;
		}
	 
	 public String acceptAppo(@PathVariable int apid) {
			if(docid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}

			if(allappList.contains(apid)) {
				Optional<Appointments> obj = apprepo.findById(apid);
				if(obj.isEmpty()) {
					log.warn("No Appointments Available");
					throw new NotFoundException("No Appointment Found");
				}
				else if(applist.size()>=1)
				{
					log.warn("Appointments Limit Reached");
					return "Appointments Limit Reached.Please Close Previous Appointment to continue";
				}
					
				String b = "booked";
				int temp = apprepo.updApp(b,docid,apid);
				if(temp==0) {
					log.warn("Error In Appointments");
					throw new ConflictException("Error In Appointments");
				}
				applist.add(apid);
				log.info("Accepted Appointment");
				return "Appointment Booked";
			}
			log.warn("No Appointment Found");
			throw new NotFoundException("No Appointment Found");
		}
	
	 public ResponseEntity<String> delAppo(@PathVariable("id")int appoid) {
			if(docid==0) {
				log.warn("Unauthorised Access");
				throw new UnauthorizedException("Need Admin Login");
			}
		
			if(applist.contains(appoid)) {
				Optional<Appointments> obj = apprepo.findById(appoid);
				if(!obj.isPresent()) {
					log.warn("Error In Closing Appointments");
					throw new ConflictException("Error while Closing Appointment");				
				}
				obj.get().setDocid(null);
				//obj.get().setPid(null);
				apprepo.deleteById(appoid);
				applist.remove(Integer.valueOf(appoid));
				log.info("Appointment Closed");
				return new ResponseEntity<>("Appointment "+appoid+" Closed Successfully",HttpStatus.OK);
			}
			log.warn("No Appointment Found To Close");
			return new ResponseEntity<>("No Appointment Found To Close",HttpStatus.NOT_FOUND);						
		}
	 
	 public ResponseEntity<String> forgotPassword(@RequestParam("email") String email){
			this.forgotPasswordService.forgotPassword(email);
			return new ResponseEntity<>("OTP sent to the registered Email Id", HttpStatus.OK);
		}
		
		
	public ResponseEntity<String> validateOtp(@RequestParam("otp") String otp, @RequestParam("password") String password){
		this.forgotPasswordService.validateOtp(otp,password);
		return new ResponseEntity<>("Password changed successfully", HttpStatus.OK);
	}
		

	public String logout() {
		if(docid==0) {
			log.warn("Unauthorised Access");
			throw new UnauthorizedException("Need Admin Login");
		}
		docid=0;
		log.info("Loggged Out");
		return "Logged Out Success";
	}

}
