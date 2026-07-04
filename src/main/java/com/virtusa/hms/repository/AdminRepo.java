package com.virtusa.hms.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.virtusa.hms.entity.Admin;

@Repository
public interface AdminRepo extends JpaRepository<Admin, String> {

	Admin findByAusername(String username);
	
	@Query("select ausername from admin where ausername=?1 and apwd=?2")
	public String adminLogin(String uname,String pwd);
}
