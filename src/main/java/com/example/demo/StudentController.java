package com.example.demo;


import java.util.*;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {
private List<Student> students = new ArrayList<>();

public StudentController() {
	students.add(new Student(1,"Niharika"));
	students.add(new Student(2,"jyosa"));
}

@GetMapping("/students/{id}")
public Student getStudentById(@PathVariable int id) {
	for(Student s: students) {
		if(s.getId()==id) {
			return s;
		}
	}
	
	//if student not found
	throw new StudentNotFoundException("Students not found with id " + id);
}
}
