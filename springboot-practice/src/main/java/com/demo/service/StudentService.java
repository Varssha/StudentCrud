package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.exception.ResourceNotFoundException;
import com.demo.model.Student;
import com.demo.repository.StudentRepository;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

	public Student addStudent(Student student) {

		return studentRepository.save(student);
	}

	// get all students
	public List<Student> getAllStudents() {
		return studentRepository.findAll();
	}

	public Student updateStudent(int id, Student student) {

		Student existingStudent = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

		existingStudent.setName(student.getName());

		return studentRepository.save(existingStudent);

	}

	public void deleteStudent(int id) {
		// TODO Auto-generated method stub
		Student existingStudent = studentRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Student not found with id: " + id));

		studentRepository.delete(existingStudent);
	}
}
