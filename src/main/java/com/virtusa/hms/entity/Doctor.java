package com.virtusa.hms.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Length;

@Entity(name="doctor")
public class Doctor {
	@Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private int docid;
	
	@NotBlank(message="doc name is mandatory")
	@Length(min=3,max=25,message="name should be in range of 3 to 25 characters")
	private String docname;
	
	@NotBlank(message="department is mandatory")
	private String department;
	
	@Pattern(regexp = "^(?=.*[0-9])"+ "(?=.*[a-z])(?=.*[A-Z])"+ "(?=.*[@#$%^!&+=])"+ "(?=\\S+$).{8,20}$",message="Invalid Password")
//	@Column(unique=true)
	@NotBlank(message="Password is mandatory")
	private String pwd;
	
	@Column(unique=true)
	@Pattern(regexp="^[6-9]\\d{9}$",message="Enter Valid MobNo")
	@NotBlank(message="MobNo is mandatory")
	private String mobno;
	

	@Size(min=12,max=100,message="The email must be between 12 to 100 characters")
	@Pattern(regexp="[a-zA-Z0-9][\\w]{2,}@gmail.com",message="Enter a valid email")
	@Column(unique=true)
	private String email;
	
	public Doctor() {
		super();
	}

	public Doctor(int docid, String docname, String department, String pwd, String mobno,String email) {
		this.docid = docid;
		this.docname = docname;
		this.department = department;
		this.pwd = pwd;
		this.mobno = mobno;
		this.email=email;
	}

	public int getDocid() {
		return docid;
	}

	public void setDocid(int docid) {
		this.docid = docid;
	}

	public String getDocname() {
		return docname;
	}

	public void setDocname(String docname) {
		this.docname = docname;
	}

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public String getMobno() {
		return mobno;
	}

	public void setMobno(String mobno) {
		this.mobno = mobno;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Doctor [docid=" + docid + ", docname=" + docname + ", department=" + department + ", pwd=" + pwd
				+ ", mobno=" + mobno + ", email=" + email + "]";
	}

	

	
	
}
