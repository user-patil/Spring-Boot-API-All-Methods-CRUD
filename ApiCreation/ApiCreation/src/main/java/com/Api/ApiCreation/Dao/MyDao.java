package com.Api.ApiCreation.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.RequestBody;

import com.Api.ApiCreation.Entity.Employee;

@Repository
public class MyDao {

	@Autowired
	SessionFactory sf;

	public String insertData(@RequestBody Employee ee) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		ss.persist(ee);
		tr.commit();
		ss.close();
		return "data inserted...!";

	}

	public String deleteData(int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Employee ee = ss.get(Employee.class, id);

		ss.remove(ee);
		tr.commit();
		ss.close();
		return "data deleted...!";

	}

	public String updateData(Employee ee, int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Employee e = ss.get(Employee.class, id);

		e.setName(ee.getName());
		e.setCity(ee.getCity());

		ss.merge(e);
		tr.commit();
		ss.close();
		return "data updated...!";

	}

	public Employee getSingleData(int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Employee e = ss.get(Employee.class, id);

		tr.commit();
		ss.close();
		return e;

	}

	public List<Employee> getAllData() {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();
		Query<Employee> query = ss.createQuery("from Employee", Employee.class);

		List<Employee> list = query.getResultList();

		tr.commit();
		ss.close();
		return list;

	}
}
