package com.virtusa.hms;

import static org.junit.Assert.assertEquals;

import java.util.List;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

import com.virtusa.hms.controller.AdminController;
import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Receiptionist;
import com.virtusa.hms.entity.Rooms;
import com.virtusa.hms.service.IAdminRepoImpl;
@RunWith(SpringRunner.class)
@SpringBootTest
class HmsApplicationTests {
	
	@Autowired
	IAdminRepoImpl admin;
	
	@Autowired
	AdminController ac;

//	@Test
//	public void showDocs() {
//		TestRestTemplate testRestTemplate
//		 = new TestRestTemplate();
//		Receiptionist r = new Receiptionist();
//		r.setRecname("minato");
//		r.setPwd("minato123");
//		ResponseEntity<String> response = testRestTemplate.
//		  getForEntity("http://localhost:8080/rec/reclogin", String.class,r);
//		 
//		Assertions.assertEquals(response.getStatusCode(), HttpStatus.OK);
//		
//	}
	
	@Test
	public void showDocs() {
		List<Doctor> li = admin.showDocs();
		assertEquals(li,ac.showDocs());
	
	}
	
	@Test
	public void showRecs() {
		List<Receiptionist> li = admin.showRecs();
		assertEquals(li,ac.showRecs());
	
	}
	
	@Test
	public void showRooms() {
		List<Rooms> li = admin.rooms();
		assertEquals(li,ac.rooms());
	
	}

}
