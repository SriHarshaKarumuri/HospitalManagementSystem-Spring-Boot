package com.virtusa.hms.entity;

import javax.persistence.CascadeType;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;

@Entity(name="rooms")
public class Rooms {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private int roomid;
	
	private String status="not booked";
	@OneToOne(cascade=CascadeType.MERGE)
	@JoinColumn(name="pid")
	private Patient pid;
	
	public Rooms() {
		super();
	}

	public Rooms(int roomid) {
		
		this.roomid = roomid;
		
	}

	public int getRoomid() {
		return roomid;
	}

	public void setRoomid(int roomid) {
		this.roomid = roomid;
	}


	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Patient getPid() {
		return pid;
	}

	public void setPid(Patient pid) {
		this.pid = pid;
	}

	@Override
	public String toString() {
		return "Rooms [roomid=" + roomid + ", status=" + status + ", pid=" + pid + "]";
	}

	

	
	
}
