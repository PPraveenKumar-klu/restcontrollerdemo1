package com.klu.restcontroller_demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.klu.restcontroller_demo.model.Student;
import com.klu.restcontroller_demo.repository.StudentRepository;

@Service
public class StudentDBService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	
	public Student addStudent(Student s) {
		return studentRepository.save(s);
	}
	
	
	public Student getStudentById(int id)
	{
		return studentRepository.findById(id).orElse(null);
	}
	
	public  List<Student> getAllStudents()
	{
		return studentRepository.findAll();
	}
	
	public void deleteStudentById(int id)
	{
		studentRepository.deleteById(id);
	}
}
