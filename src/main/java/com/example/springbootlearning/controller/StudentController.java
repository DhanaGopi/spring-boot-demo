package com.example.springbootlearning.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.springbootlearning.entity.Student;
import com.example.springbootlearning.repository.StudentRepository;

//to make this as rest contoller
@RestController
public class StudentController {
	
	//to use the StudentRepository 
	
	@Autowired
	StudentRepository studentrepo;
	
	//to fetch all the students,a list of student is returned
	//localhost:8080/students--->this url will hit and fetch the students
	@GetMapping("/students")
	public List<Student> getStudents(){
		//to fetch the data from jpa
		
	List<Student> students=studentrepo.findAll();
		return students;
		
	}
	
	//localhost:8080/students/1--->this url will hit and fetch the student with id as 1
		@GetMapping("/students/{id}")
		//id is a path variable and its type is int
		public Student getStudent(@PathVariable int id) {
			//from repository we have a method to find value with id
			//findById(id)--it will return Optional ,to get Student data we are using get()
		Student student=	studentrepo.findById(id).get();
		return student;
		
		}
		
		//localhost:8080/student/add--used to add the data
		
		@PostMapping("/student/add")
		//to show the status code as 201 instead of 200
		@ResponseStatus(code=HttpStatus.CREATED)
		public Student createStudent(@RequestBody Student student) {
			studentrepo.save(student);
			return student;
		}
		
		
		//localhost:8080/student/add--update the student data based on id
		@PutMapping("student/update/{id}")
       public Student updateStudent(@PathVariable int id) {
			Student student=studentrepo.findById(id).get();
			student.setBranch("CSE");
			studentrepo.save(student);
		    return student;
			
		}
		//localhost:8080/student/delete/id
		@DeleteMapping("/student/delete/{id}")
		public Student deleteStudent(@PathVariable int id) {
			Student student =studentrepo.findById(id).get();
			studentrepo.delete(student);
			return student;
			
		}
}
