package com.camelloncase.student_service.controller;

import com.camelloncase.student_service.domain.Student;
import com.camelloncase.student_service.domain.dto.StudentRequest;
import com.camelloncase.student_service.domain.dto.StudentResponse;
import com.camelloncase.student_service.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin("*")
@RestController
@RequestMapping("/student")
public class StudentController {

	@Autowired
	private StudentService studentService;

	@GetMapping("/{id}")
	public ResponseEntity<?> fetchStudentById(@PathVariable int id){
		return studentService.fetchStudentById(id);
	}

	@GetMapping
	public ResponseEntity<?> fetchStudents(){
		return studentService.fetchStudents();
	}

	@PostMapping
	public ResponseEntity<StudentResponse> createStudent(@RequestBody @Valid StudentRequest studentRequest){
		return ResponseEntity.status(HttpStatus.CREATED).body(studentService.createStudent(studentRequest));
	}

}
