package com.Api.ApiCreation.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Api.ApiCreation.Entity.Employee;
import com.Api.ApiCreation.Servise.MyService;

@RestController
public class MyController {

	@Autowired
	MyService ms;

	@PostMapping("/register")
	public String insertData(@RequestBody Employee ee) {
		return ms.insertData(ee);

	}

	@DeleteMapping("/remove/{id}")
	public String deleteData(@PathVariable int id) {
		return ms.deleteData(id);

	}

	@PutMapping("/update")
	public String updateData(@RequestBody Employee ee, @RequestParam int id) {
		return ms.updateData(ee, id);

	}

	@GetMapping("/getSingleData")
	public Employee getSingleData(@RequestParam int id) {
		return ms.getSingleData(id);

	}

	@GetMapping("/getAllData")
	public List<Employee> getAllData() {
		return ms.getAllData();

	}
}
