package com.klu.restcontroller_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.klu.restcontroller_demo.model.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
	

}
