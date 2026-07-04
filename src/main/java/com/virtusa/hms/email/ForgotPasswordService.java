package com.virtusa.hms.email;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Receiptionist;
import com.virtusa.hms.exceptionhandlers.InvalidOtpException;
import com.virtusa.hms.exceptionhandlers.ResourceNotFoundException;
import com.virtusa.hms.repository.DoctorRepo;
import com.virtusa.hms.repository.ReceiptionistRepo;

@Service
public class ForgotPasswordService {
	
	@Autowired
	private DoctorRepo docrepo;
	
	@Autowired
	ReceiptionistRepo recrepo;
	
	@Autowired
	private EmailService emailService;

	
	
	int otp=0;
	Doctor doc=null;
	Receiptionist rec = null;

	public void forgotPassword(String email) {
		doc=this.docrepo.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("Doctor","Email-Id",email));
		 
		//generating random 6-digit number
		otp=ThreadLocalRandom.current().nextInt(100000, 999999);
		emailService.email(String.format("The OTP is : %s", String.valueOf(otp)), "OTP - Forgot Password", email);
	}
	
	public void forgotPasswordRec(String email) {
		rec=this.recrepo.findByEmail(email).orElseThrow(()->new ResourceNotFoundException("Receiptionist","Email-Id",email));
		 
		//generating random 6-digit number
		otp=ThreadLocalRandom.current().nextInt(100000, 999999);
		emailService.email(String.format("The OTP is : %s", String.valueOf(otp)), "OTP - Forgot Password", email);
	}
	
	public void validateOtp(String enteredOtp, String newPassword) {
		if(enteredOtp.equals(String.valueOf(otp))) {
			doc.setPwd(newPassword);		
			this.docrepo.save(doc);
			this.emailService.email(String.format("Password against email : %s changed successfully", doc.getEmail()), "Alert!! Password Changed", doc.getEmail());
		}
		else {
			throw new InvalidOtpException();
		}
	}
	
	public void validateOtpRec(String enteredOtp, String newPassword) {
		if(enteredOtp.equals(String.valueOf(otp))) {
			rec.setPwd(newPassword);		
			this.recrepo.save(rec);
			this.emailService.email(String.format("Password against email : %s changed successfully", rec.getEmail()), "Alert!! Password Changed", rec.getEmail());
		}
		else {
			throw new InvalidOtpException();
		}
	}
}

