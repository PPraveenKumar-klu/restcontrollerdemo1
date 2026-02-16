package com.klu.restcontroller_demo.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


import org.springframework.stereotype.Service;

import com.klu.restcontroller_demo.model.Student;

@Service
public class StudentService {
    
    List<Student> students = Collections.synchronizedList(new ArrayList<>());
    
    
    public Student addStudent(Student s) {
        students.add(new Student(s.getId(), s.getName(), s.getEmail()));
        return s;
    }


    public List<Student> getAllStudents() {
        synchronized (students) {
            return students;
        }
    }
    
    public Student getStudentById(int id) {
		synchronized (students) {
			return students.stream()
					.filter(s -> s.getId() == id)
					.findFirst()
					.orElse(null);
		}
	}

}