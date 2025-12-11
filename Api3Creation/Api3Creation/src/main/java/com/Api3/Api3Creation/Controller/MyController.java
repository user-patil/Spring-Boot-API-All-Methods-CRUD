package com.Api3.Api3Creation.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Api3.Api3Creation.Entities.Patient;
import com.Api3.Api3Creation.Service.MyService;

@RestController
@RequestMapping("/Hospital")
public class MyController {
	@Autowired
	MyService ms;

	@PostMapping("/register")
	public String insertData(@RequestBody Patient p) {
		return ms.insertData(p);

	}
	
	@DeleteMapping("/deleteData/{id}")
	public String deleteData(@PathVariable int id) {
		return ms.deleteData(id);
	}
	
	@PutMapping("/updateData/{id}")
	public String UpdateData(@RequestBody Patient pp , @PathVariable int id) {
		return ms.updateData(pp, id);
	}
	
	@GetMapping("/getSingleData/{id}")
	public Patient getSingleData(@PathVariable int id) {
		return ms.getSingleData(id);
	}

	@GetMapping("/getAllData")
	public List<Patient> getAllData(){
		return ms.getAllData();
	}
}
