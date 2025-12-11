package com.Api.ApiCreation.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Employee {

	@Id
	int empId;
	
	String name;
	String salary;
	String city;
	
	public int getEmpId() {
		return empId;
	}

	public void setEmpId(int empId) {
		this.empId = empId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getSalary() {
		return salary;
	}

	public void setSalary(String salary) {
		this.salary = salary;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	

	@Override
	public String toString() {
		return "Employee [empId=" + empId + ", name=" + name + ", salary=" + salary + ", city=" + city+"]";
	}

	public Employee(int empId, String name, String salary, String city) {
		super();
		this.empId = empId;
		this.name = name;
		this.salary = salary;
		this.city = city;
		
	}

	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}

}
