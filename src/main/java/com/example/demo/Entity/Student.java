package com.example.demo.Entity;

public class Student {
	
	int rollno;
	String name;
	int age;
	String gender;
	String email;
	
	
	public Student() {
		super();
		
	}
	public Student(int rollno, String name, int age, String gender, String email) {
		super();
		this.rollno = rollno;
		this.name = name;
		this.age = age;
		this.gender = gender;
		this.email = email;
	}
	public int getRollno() {
		return rollno;
	}
	public void setRollno(int rollno) {
		this.rollno = rollno;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public String getGender() {
		return gender;
	}
	public void setGender(String gender) {
		this.gender = gender;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	
	
}
