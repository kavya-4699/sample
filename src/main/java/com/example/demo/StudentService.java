package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StudentService {
	@Autowired
	StudentRepository repository;
	
	public Student saveStudent(Student student) {
		return repository.save(student);
	}
	
	public Student updateStudent(Student student) {
		return repository.save(student);
	}
	
	public void deleteStudent(int id) {
		repository.deleteById(id);
	}
	public List<Student> getStudents(){
		return repository.findAll();
	}
	
	public Student getStudentById(int id) {
		return repository.findById(id).orElse(null);
	}

}
