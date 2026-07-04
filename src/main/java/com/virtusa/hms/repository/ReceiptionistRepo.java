package com.virtusa.hms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Receiptionist;

@Repository
public interface ReceiptionistRepo extends JpaRepository<Receiptionist, Integer> {
	
	@Query("select recid from receiptionist where recname=?1 and pwd=?2")
	public List<Integer> checkLogin(String recname,String pwd);
	
	public Optional<Receiptionist> findByEmail(String email);
	
	@Query("select c from receiptionist c where c.mobno = ?1 and c.recid != ?2")
    public List<Receiptionist> findByMobno(String mobno,int recid);
	
}
