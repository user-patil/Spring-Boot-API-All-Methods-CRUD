package com.Api2.Api2Creation.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Student {

	@Id
	int stdId;
	
	String name;
	String course;
	String city;
	public int getStdId() {
		return stdId;
	}
	public void setStdId(int stdId) {
		this.stdId = stdId;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getCourse() {
		return course;
	}
	public void setCourse(String course) {
		this.course = course;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public Student(int stdId, String name, String course, String city) {
		super();
		this.stdId = stdId;
		this.name = name;
		this.course = course;
		this.city = city;
	}
	@Override
	public String toString() {
		return "Student [stdId=" + stdId + ", name=" + name + ", Course=" + course + ", city=" + city + "]";
	}
	public Student() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	
}
