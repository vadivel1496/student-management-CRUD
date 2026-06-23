package com.demo.studentapp.exception;

public class StudentNotFoundException extends RuntimeException{

	public StudentNotFoundException(Long id) {
		super("Student not found with ID: "+id);
	}
	
	public StudentNotFoundException(String msg) {
		super(msg);
	}
}
