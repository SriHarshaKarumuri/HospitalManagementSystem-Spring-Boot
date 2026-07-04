package com.virtusa.hms.entity;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.validation.constraints.NotBlank;

import org.hibernate.validator.constraints.Length;

@Entity(name="appointments")
public class Appointments {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY) 
	private int apid;
	
	@OneToOne(cascade=CascadeType.MERGE)
	@JoinColumn(name="pid")
	private Patient pid;
	
	@Length(min=3,max=25,message="name should be in range of 3 to 25 characters")
	@Column(unique=true)
	private String pname;
	
	@OneToOne(cascade=CascadeType.MERGE)
	@JoinColumn(name="docid")
	private Doctor docid;
	
	@NotBlank(message="problem is mandatory")
	private String problem;
	
	private String status="pending";
	
	
	public Appointments() {
		super();
	}

	public Appointments(int apid, String pname, String problem) {
		
		this.apid = apid;
		this.pname = pname;
		this.problem=problem;
	}

	public int getApid() {
		return apid;
	}


	public void setApid(int apid) {
		this.apid = apid;
	}


	public Patient getPid() {
		return pid;
	}


	public void setPid(Patient pid) {
		this.pid = pid;
	}


	public String getPname() {
		return pname;
	}


	public void setPname(String pname) {
		this.pname = pname;
	}
	
	public String getProblem() {
		return problem;
	}


	public void setProblem(String problem) {
		this.problem = problem;
	}
	

	public String getStatus() {
		return status;
	}


	public void setStatus(String status) {
		this.status = status;
	}


	public Doctor getDocid() {
		return docid;
	}


	public void setDocid(Doctor docid) {
		this.docid = docid;
	}


	@Override
	public String toString() {
		return "Appointments [apid=" + apid + ", pid=" + pid + ", pname=" + pname + ", docid=" + docid + ", problem="
				+ problem + ", status=" + status + "]";
	}
	
}
