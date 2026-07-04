package com.virtusa.hms.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.hibernate.validator.constraints.Length;

@Entity(name="receiptionist")
public class Receiptionist {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int recid;
	
	@NotBlank(message="rec name is mandatory")
	@Length(min=3,max=25,message="name should be in range of 3 to 25 characters")
	private String recname;
	
	@Column(unique=true)
	@NotBlank(message="MobNo is mandatory")
	@Pattern(regexp="^[6-9]\\d{9}$",message="Enter Valid MobNo")
	private String mobno;
	
	@NotBlank(message="Address is mandatory")
	private String address;
	
	@NotBlank(message="Password is mandatory")
//	@Column(unique=true)
	@Pattern(regexp = "^(?=.*[0-9])"+ "(?=.*[a-z])(?=.*[A-Z])"+ "(?=.*[@#$%^!&+=])"+ "(?=\\S+$).{8,20}$",message="Weak Password")
	private String pwd;
	

	@Size(min=12,max=100,message="The email must be between 12 to 100 characters")
	@Pattern(regexp="[a-zA-Z0-9][\\w]{2,}@gmail.com",message="Enter a valid email")
	@Column(unique=true)
	private String email;
	
//	@OneToOne(cascade=CascadeType.ALL, fetch=FetchType.EAGER)
//	@JoinColumn(name="roleid")
//	private Role role;
	
	public Receiptionist() {
		super();
	}
	
	public Receiptionist(int recid, String recname, String mobno, String address, String pwd,Role role,String email) {
		
		this.recid = recid;
		this.recname = recname;
		this.mobno = mobno;
		this.address = address;
		this.pwd=pwd;
		this.email=email;
		//this.role=role;
	}
	
	public int getRecid() {
		return recid;
	}
	
	public void setRecid(int recid) {
		this.recid = recid;
	}
	
	public String getRecname() {
		return recname;
	}
	
	public void setRecname(String recname) {
		this.recname = recname;
	}
	
	public String getMobno() {
		return mobno;
	}
	
	public void setMobno(String mobno) {
		this.mobno = mobno;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String toString() {
		return "Receiptionist [recid=" + recid + ", recname=" + recname + ", mobno=" + mobno + ", address=" + address
				+ ", pwd=" + pwd + ", email=" + email + "]";
	}
	
	
//	public Role getRole() {
//		return role;
//	}
//
//	public void setRole(Role role) {
//		this.role = role;
//	}

	

	
	
	

	
}
