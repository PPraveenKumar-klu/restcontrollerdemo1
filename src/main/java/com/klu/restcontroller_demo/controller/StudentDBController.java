package com.klu.restcontroller_demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klu.restcontroller_demo.model.Student;
import com.klu.restcontroller_demo.service.StudentDBService;

@RestController
public class StudentDBController {

	@Autowired
	private StudentDBService sds;
	
	@PostMapping("/students")
	public Student insert(@RequestBody Student s) {
		return sds.addStudent(s);
	}
	
	@GetMapping("/students/{id}")
	public Student getStudentById(@PathVariable int  id)
	{
		return sds.getStudentById(id);
	}
	
	@GetMapping("/students")	
	public List<Student> getAll()
	{
		return sds.getAllStudents();
	}
	
	@DeleteMapping("/students/{id}")
	public void deleteStudent(@PathVariable int id)
	{
		sds.deleteStudentById(id);
	}
	
	@PatchMapping("/students/{id}")
	public Student updateStudentName(@PathVariable int id, @RequestBody Student s)
	{
		Student existingStudent=sds.getStudentById(id);
		if(s.getName()!=null)
			existingStudent.setName(s.getName());
		
		return sds.addStudent(existingStudent);
	}
}
