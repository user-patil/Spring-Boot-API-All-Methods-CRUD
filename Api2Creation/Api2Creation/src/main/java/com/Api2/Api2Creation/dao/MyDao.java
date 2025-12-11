package com.Api2.Api2Creation.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.Api2.Api2Creation.Entities.Student;

@Repository
public class MyDao {

	@Autowired
	SessionFactory sf;

	public String insertData(Student std) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		ss.persist(std);
		tr.commit();
		ss.close();
		return "Data inserted.....!";

	}

	public String deleteData(int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Student s = ss.get(Student.class, id);

		ss.remove(s);
		tr.commit();
		ss.close();
		return "Data deleted.....!";

	}

	public String updateData(Student std, int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Student s = ss.get(Student.class, id);
		s.setName(std.getName());
		ss.merge(s);

		tr.commit();
		ss.close();
		return "Data updated.....!";

	}

	public Student getStdData(int id) {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Student s = ss.get(Student.class, id);

		tr.commit();
		ss.close();
		return s;

	}

	public List<Student> getStdAllData() {

		Session ss = sf.openSession();
		Transaction tr = ss.beginTransaction();

		Query<Student> query = ss.createQuery("from Student", Student.class);
		List<Student> list = query.getResultList();

		tr.commit();
		ss.close();
		return list;

	}

}
