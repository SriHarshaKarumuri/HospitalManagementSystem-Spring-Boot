package com.virtusa.hms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.virtusa.hms.entity.Doctor;
import com.virtusa.hms.entity.Patient;

@Repository
public interface DoctorRepo extends JpaRepository<Doctor, Integer> {
	
	public Optional<Doctor> findByEmail(String email);
	
	@Query("select docid from doctor d where d.department=?1")
	public List<Integer> docIdByProb(String problem);
	
	@Query("select pid,gender,mobno,pname,problem from patient a where a.problem=?1")
	public List<Patient> patList(String prob);
	
	@Query("select docid from doctor where docname=?1 and pwd=?2")
	public int login(String docname,String pwd);
	
	@Query("select department from doctor where docid=?1")
	public String getProByDocId(int docid);
	
	@Query("select docid from doctor where docname=?1 and pwd=?2")
	public List<Integer> checkLogin(String docname,String pwd);

	@Query("select c from doctor c where c.mobno = ?1 and c.docid != ?2")
    public List<Doctor> findByMobno(String mobno,int docid);

//	@Query("select d from doctor where dname=?1 and pwd=?2")
//	public Optional<Doctor> findByUserPass(String username, String pass);

}
