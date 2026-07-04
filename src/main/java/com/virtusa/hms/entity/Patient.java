package com.virtusa.hms.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

import org.hibernate.validator.constraints.Length;

@Entity(name="patient")
public class Patient {

	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int pid;
	
	@NotBlank(message="patient name is mandatory")
	@Length(min=3,max=25,message="name should be in range of 3 to 25 characters")
	@Column(unique=true)
	private String pname;
	
	@NotBlank(message="mobile number required")
	@Length(min=10,max=10,message="name should be in range of 3 to 25 characters")
	private String mobno;
	
	@Pattern(regexp = "^[mfMF]{1}",message="M for Male F for Female")
	private String gender;
	
	@NotBlank(message="problem is mandatory")
	private String problem;
	
	public Patient() {
		
	}

	public Patient(int pid, String pname, String mobno, String gender,String problem) {
		this.pid = pid;
		this.pname = pname;
		this.mobno = mobno;
		this.gender = gender;
		this.problem=problem;
	}

	public int getPid() {
		return pid;
	}

	public void setPid(int pid) {
		this.pid = pid;
	}

	public String getPname() {
		return pname;
	}

	public void setPname(String pname) {
		this.pname = pname;
	}

	public String getMobno() {
		return mobno;
	}

	public void setMobno(String mobno) {
		this.mobno = mobno;
	}

	public String getGender() {
		return gender;
	}

	public void setGender(String gender) {
		this.gender = gender;
	}


	public String getProblem() {
		return problem;
	}

	public void setProblem(String problem) {
		this.problem = problem;
	}

	@Override
	public String toString() {
		return "Patient [pid=" + pid + ", pname=" + pname + ", mobno=" + mobno + ", gender=" + gender + ", problem="
				+ problem + "]";
	}

	

	
	
	
}
