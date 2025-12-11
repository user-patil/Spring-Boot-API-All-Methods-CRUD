package com.Api3.Api3Creation.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Api3.Api3Creation.Dao.MyDao;
import com.Api3.Api3Creation.Entities.Patient;

@Service
public class MyService {

	@Autowired
	MyDao dao;

	public String insertData(Patient p) {
		return dao.insertData(p);

	}
	
	public String deleteData(int id) {
		
		return dao.deleteData(id);
	
		
	}
	

   public String updateData(Patient pp,int id) {
	   
	   return dao.updateData(pp, id);
   }
   
   
   public Patient getSingleData(int id) {
	   return dao.getSingleData(id);
   }
   
   
   public List<Patient> getAllData(){
	   return dao.getAllData();
   }
}
