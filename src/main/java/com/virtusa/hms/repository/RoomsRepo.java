package com.virtusa.hms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.virtusa.hms.entity.Patient;
import com.virtusa.hms.entity.Rooms;

@Repository
public interface RoomsRepo extends JpaRepository<Rooms, Integer> {
	
	@Query("select roomid from rooms where status='not booked'")
	public List<Integer> availRooms();
	
	@Query("select roomid from rooms where status='booked'")
	public List<Integer> bookedRooms();
	
	@Query("select roomid from rooms where pid=?1")
	public List<Integer> getRoomByPid(Patient pid);
	
	@Modifying
	@Query("update rooms set status='not booked',pid=null where roomid=?1")
	public void roomUpdByRid(int rid);

	@Modifying
	@Query("update rooms set status='not booked' where roomid=?1")
	public void setFree(int roomid);

}
