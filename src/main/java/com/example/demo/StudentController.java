package com.example.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {
  @Autowired
  StudentService service;
  @PostMapping // Create
  public Student addStudent(@RequestBody Student student) {
	  return service.saveStudent(student);
  }
  @GetMapping("/{id}") // Read
  public List<Student> getStudents(){
	  return service.getStudents();
  }
  
  
 @PutMapping // Update
 public Student updateStudent(@RequestBody Student student) {
	 return service.updateStudent(student);
 }
  
 @DeleteMapping("/{id}")
 public String deleteStudent(@PathVariable int id) 
 {
	 service.deleteStudent(id);
	 return "Student deleted";
 }
  @GetMapping("/welcome")
  public String welcome() {

      return "Welcome Admin";
  }
  
  @PostMapping("/login")
  public String login(
          @RequestBody LoginRequest request) {

      if(request.getUsername()
              .equals("admin")
          &&
         request.getPassword()
              .equals("admin123")) {

          return JwtUtil.generateToken(
                  request.getUsername());
      }

      return "Invalid User";
  }

}
