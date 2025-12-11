package com.Api2.Api2Creation.Controller;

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

import com.Api2.Api2Creation.Entities.Student;
import com.Api2.Api2Creation.Service.MyService;

@RestController
@RequestMapping("/student")
public class MyController {

	@Autowired
	MyService s;

	@PostMapping("/register")
	public String insertData(@RequestBody Student std) {
		return s.insertData(std);

	}

	@DeleteMapping("/removeStdData/{id}")
	public String deleteData(@PathVariable int id) {
		return s.deleteData(id);

	}

	@PutMapping("/updatedStdData/{id}")
	public String updateData(@RequestBody Student std, @PathVariable int id) {
		return s.updateData(std, id);

	}

	@GetMapping("/getStdData/{id}")
	public Student getStdData(@PathVariable int id) {
		return s.getStdData(id);
	}
	
	

	@GetMapping("/getStdAllData")
	public List<Student> getStdAllData() {
		return s.getStdAllData();

	}

}
