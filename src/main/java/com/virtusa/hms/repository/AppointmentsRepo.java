package com.virtusa.hms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.virtusa.hms.entity.Appointments;
import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Patient;

@Transactional
@Repository
public interface AppointmentsRepo extends JpaRepository<Appointments, Integer> {
	
//	Doctor findById(int docid);
	
	@Query("select a from appointments a where a.docid=?1")
	public List<Appointments> appointments(Doctor docid);

	@Query("select apid from appointments where docid=?1")
	public List<Integer> appList(Doctor doc);
	
	@Query("select a from appointments a where status='pending'")
	public List<Appointments> pendAppo();
	
//	@Query("select apid from appointments where docid=?1")
//	public List<Integer> appoByDoc(int docid);
	
	@Query("select apid from appointments where pid=?1")
	public List<Integer> appoByPat(Patient pid);
	
	@Query("select apid from appointments a where a.problem=?1")
	public List<Integer> showAppoByProb(String problem);

	@Modifying
	@Query(value="update appointments a set a.status = ?,a.docid = ? where a.apid = ?",nativeQuery=true)
	public int updApp(String status,int docid,int apid);
}
