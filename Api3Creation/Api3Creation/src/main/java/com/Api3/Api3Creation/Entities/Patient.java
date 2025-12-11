package com.Api3.Api3Creation.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Patient {
	@Id
	int patientId;
	
	String name;
	String city;

	public int getPatientId() {
		return patientId;
	}

	public void setPatientId(int patientId) {
		this.patientId = patientId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public Patient(int patientId, String name, String city) {
		super();
		this.patientId = patientId;
		this.name = name;
		this.city = city;
	}

	@Override
	public String toString() {
		return "Patient [patientId=" + patientId + ", name=" + name + ", city=" + city + "]";
	}

	public Patient() {
		super();
		// TODO Auto-generated constructor stub
	}

}
