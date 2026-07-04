package com.virtusa.hms.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.hateoas.EntityModel;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Receiptionist;
import com.virtusa.hms.entity.Rooms;
import com.virtusa.hms.service.IAdminRepoImpl;

@RestController
@RequestMapping("/admin")
public class AdminController {
	
	@Autowired
	IAdminRepoImpl admin;

	@PostMapping("/login")
	public ResponseEntity<String> adminLogin(@RequestParam("email") String email,@RequestParam("pwd") String pwd){
		return admin.adminLogin(email, pwd);
	}
	
	@GetMapping("/showrecs")
	public List<Receiptionist> showRecs(){
		return admin.showRecs();
	}
	
	@PostMapping("/rec")
	public ResponseEntity<String> addRec(@RequestBody Receiptionist rec) {
		return admin.addRec(rec);
	}
	
	@GetMapping("/rec/{recid}")
	public Optional<Receiptionist> recInfo(@PathVariable int recid) {
		return admin.recInfo(recid);
	}
	
	@DeleteMapping("/delrec/{id}")
	public ResponseEntity<String> delRec(@PathVariable("id")int recid) {
		return admin.delRec(recid);
	}
	
	@GetMapping("/showdocs")
	public List<Doctor> showDocs(){
		return admin.showDocs();
	}
	
	@PostMapping("/doc")
	public ResponseEntity<String> addDoc(@RequestBody Doctor doc) {
		return admin.addDoc(doc);
	}
	
	@GetMapping("/doc/{docid}")
	public Optional<Doctor> docById(@PathVariable int docid) {
		return admin.docById(docid);
	}
	
	@GetMapping("/docprob/{id}")
	public List<Doctor> getDocByProblem(@PathVariable("id") String prob) {
		return admin.getDocByProblem(prob);
	}
	
	@DeleteMapping("/deldoc/{id}")
	public String delDoctor(@PathVariable("id")int docid) {
		return admin.delDoctor(docid);
	}
	
	@GetMapping("/showrooms")
	public List<Rooms> rooms(){
		return admin.rooms();
	}
	
	@GetMapping("/room")
	public String addRoom() {
		return admin.addRoom();
	}
	
	@DeleteMapping("/delroom/{id}")
	public ResponseEntity<String> delRoom(@PathVariable("id")int roomid) {
		return admin.delRoom(roomid);
	}
	
	@GetMapping("/logout")
	public String logout() {
		return admin.logout();
	}

}
