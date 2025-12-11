package com.Api.ApiCreation.Servise;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Api.ApiCreation.Dao.MyDao;
import com.Api.ApiCreation.Entity.Employee;

@Service
public class MyService {

	@Autowired
	MyDao dao;

	public String insertData(Employee ee) {

		return dao.insertData(ee);

	}

	public String deleteData(int id) {

		return dao.deleteData(id);

	}

	public String updateData(Employee ee, int id) {

		return dao.updateData(ee, id);

	}

	public Employee getSingleData(int id) {

		return dao.getSingleData(id);

	}

	public List<Employee>getAllData() {

		return dao.getAllData();

	}

}
