package com.Api2.Api2Creation.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Api2.Api2Creation.Entities.Student;
import com.Api2.Api2Creation.dao.MyDao;

@Service
public class MyService {

	@Autowired
	MyDao dao;

	public String insertData(Student std) {

		return dao.insertData(std);

	}

	public String deleteData(int id) {

		return dao.deleteData(id);

	}

	public String updateData(Student std, int id) {

		return dao.updateData(std, id);

	}

	public Student getStdData(int id) {

		return dao.getStdData(id);

	}

	public List<Student> getStdAllData() {

		return dao.getStdAllData();

	}
}
