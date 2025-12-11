package com.Api3.Api3Creation.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Api3.Api3Creation.Entities.Patient;



@Repository
public class MyDao {

	@Autowired
	SessionFactory sf;

	public String insertData(Patient p) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		ss.persist(p);
		tr.commit();
		ss.close();

		return "Data inserted...!";

	}

	public String deleteData(int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Patient ee = ss.get(Patient.class, id);

		ss.remove(ee);
		tr.commit();
		ss.close();

		return "data deleted...!";
	}

	public String updateData(Patient pp, int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Patient p = ss.get(Patient.class, id);
		p.setCity(pp.getCity());

		ss.merge(p);
		tr.commit();
		ss.close();

		return "data updated...!";
	}

	public Patient getSingleData(int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		
		Patient p=ss.get(Patient.class, id);

		tr.commit();
		ss.close();
		return p;

	}
	
	public List<Patient> getAllData() {
		
		Session ss=sf.openSession();
		Transaction tr= ss.beginTransaction();
		
		Query<Patient> query=ss.createQuery("from Patient",Patient.class);
		List<Patient> list=query.getResultList();
		
		tr.commit();
		ss.close();
		return list ; 
	}

}
