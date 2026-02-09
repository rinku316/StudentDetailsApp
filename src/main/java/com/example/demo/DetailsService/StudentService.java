package com.example.demo.DetailsService;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Student;


@Service
public class StudentService {

	public Student getStudent(int rollno, String name, int age, String gender, String email) {
		// TODO Auto-generated method stub
		Student student = new Student(rollno, name, age, gender, email);
		
		return student;
	}
	
	
	
	
}
