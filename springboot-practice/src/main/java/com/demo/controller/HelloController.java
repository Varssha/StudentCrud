package com.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.exception.ResourceNotFoundException;
import com.demo.model.Student;
import com.demo.response.ApiResponse;
import com.demo.service.StudentService;

@RestController
public class HelloController {

	@Autowired
	public StudentService studentService;

	@GetMapping("/hello")
	public String hello() {
		return "Hello Varsha!";
	}

	

	// add new student to post api

	@PostMapping("/students")
	public ApiResponse addStudent(@RequestBody Student student) {
		if (student.getName() == null || student.getName().isEmpty()) {
			throw new ResourceNotFoundException("Student name is required");
		}
		// logic to save student to database
		Student stud = studentService.addStudent(student);

		ApiResponse response = new ApiResponse();
		response.setMessage("Student added successfully");
		response.setData(stud);

		return response;
	}

	@GetMapping("/allstudents")
	public List<Student> getAllSTudents() {

		return studentService.getAllStudents();
	}
	
	
	
	//update student details
	@PutMapping("/students/{id}")
	public ApiResponse updateStudent(@PathVariable int id,@RequestBody Student student) {
		if (student.getId() == 0) {
			throw new ResourceNotFoundException("Student id is required for update");
		}
		// logic to update student in database
		Student updatedStudent = studentService.updateStudent(id,student);

		ApiResponse response = new ApiResponse();
		response.setMessage("Student updated successfully");
		response.setData(updatedStudent);

		return response;
	}
	
	//delete student details
	@DeleteMapping("/students/{id}")
	public ApiResponse deleteStudent(@PathVariable int id) {
		if (id == 0) {
			throw new ResourceNotFoundException("Student id is required for delete");
		}
		// logic to delete student from database
		studentService.deleteStudent(id);

		ApiResponse response = new ApiResponse();
		response.setMessage("Student deleted successfully");
		response.setData(null);

		return response;
	}
	
}
