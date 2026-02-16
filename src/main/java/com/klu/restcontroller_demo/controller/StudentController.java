package com.klu.restcontroller_demo.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.klu.restcontroller_demo.model.Student;
import com.klu.restcontroller_demo.service.StudentService;

@RestController
public class StudentController {

	private StudentService ss;
	
	public StudentController(StudentService ss) {
		this.ss = ss;
	}
	
	@PostMapping("/student")
	public ResponseEntity<Student> addStudent(@RequestBody Student s) {
		
		Student saved = ss.addStudent(s);
		return ResponseEntity.status(HttpStatus.CREATED).body(saved);
	}
	
	@GetMapping("/students")
	public ResponseEntity<List<Student>> getAllStudents() {
		return ResponseEntity.ok(ss.getAllStudents());
	}
	
	@GetMapping("/student/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable int id) {
		Student s = ss.getStudentById(id);
		if (s != null) {
			return ResponseEntity.ok(s);
		} else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
		}
	}

}