package com.example.demo.detailsController;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.demo.DetailsService.StudentService;
import com.example.demo.Entity.Student;

@Controller
public class StudentController {
	
	@Autowired
	StudentService studentService;

	@GetMapping("/")
	public String welcome() {
		return "index";
	}
	
	                               
	@PostMapping("/student")
	@ResponseBody
	public Student getStudent(@RequestParam int rollno, @RequestParam String name, @RequestParam int age, @RequestParam String gender, @RequestParam String email ) {
		Student student = studentService.getStudent (rollno, name, age, gender, email);
		return student;
	
	}
	
	
}
