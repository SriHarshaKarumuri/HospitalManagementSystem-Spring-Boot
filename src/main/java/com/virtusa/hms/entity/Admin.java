package com.virtusa.hms.entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity(name="admin")
public class Admin {
	@Id
	private String ausername;
	private String apwd;
	public String getAusername() {
		return ausername;
	}
	public void setAusername(String ausername) {
		this.ausername = ausername;
	}
	public String getApwd() {
		return apwd;
	}
	public void setApwd(String apwd) {
		this.apwd = apwd;
	}
	public Admin() {
		super();
	}
	public Admin(String ausername, String apwd) {
		
		this.ausername = ausername;
		this.apwd = apwd;
	}
	@Override
	public String toString() {
		return "Admin [ausername=" + ausername + ", apwd=" + apwd + "]";
	}
	
	

}
