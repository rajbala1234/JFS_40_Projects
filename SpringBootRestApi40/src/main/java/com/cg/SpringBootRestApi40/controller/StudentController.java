package com.cg.SpringBootRestApi40.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.cg.SpringBootRestApi40.entity.Student;
import com.cg.SpringBootRestApi40.service.StudentService;

@RestController
public class StudentController {
	@Autowired
	StudentService service;

	// 1.fetch all student
	@GetMapping("/getAll")
	public List<Student> fetchAllStudent() {
		return service.getAllStudent();

	}

	// 2.fetch one student
	@GetMapping("/get/{id}")
	public Student fetchStudent(@PathVariable int id) {
		return service.getStudent(id);
	}
	
	//3.save student
	@PostMapping("/save")
	public void saveStudent(@RequestBody   Student s)
	{
		service.saveStudent(s);
	}
	
	//4.update student
	@PutMapping("/update/{id}")
	public Student updateStudent(@PathVariable   int id, @RequestBody  Student s)
	{
		return service.updateStudent(id, s);
	}
	
	//5.delete Student
	@DeleteMapping("/delete/{id}")
	public String deleteStudent(@PathVariable  int id)
	{
		service.deleteStudent(id);
		return"deleted";
	}
	

}
