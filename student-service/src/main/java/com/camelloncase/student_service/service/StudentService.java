package com.camelloncase.student_service.service;

import com.camelloncase.student_service.domain.Student;
import com.camelloncase.student_service.domain.dto.School;
import com.camelloncase.student_service.domain.dto.StudentRequest;
import com.camelloncase.student_service.domain.dto.StudentResponse;
import com.camelloncase.student_service.infrastructure.StudentRepository;
import jakarta.persistence.EntityExistsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

	@Autowired
	private StudentRepository studentRepository;

	@Autowired
	private RestTemplate restTemplate;

	public StudentResponse createStudent(StudentRequest studentRequest){

		studentRepository.findByNameIgnoreCase(studentRequest.name())
				.ifPresent(student -> { throw new EntityExistsException("Student already exists");
				});

		Student student = new Student();
		student.setAge(studentRequest.age());
		student.setName(studentRequest.name());
		student.setGender(studentRequest.gender());
		student.setSchoolId(studentRequest.schoolId());

		return toResponse(studentRepository.save(student));

	}

	public ResponseEntity<?> fetchStudentById(int id){
		Optional<Student> student =  studentRepository.findById(id);
		if(student.isPresent()){
			return new ResponseEntity<>(toResponse(student.orElse(null)), HttpStatus.OK);
		}else{
			return new ResponseEntity<>("No Student Found",HttpStatus.NOT_FOUND);
		}
	}

	public ResponseEntity<?> fetchStudents(){
		List<Student> students = studentRepository.findAll();
		if(!students.isEmpty()){
			return new ResponseEntity<List<Student>>(students, HttpStatus.OK);
		}else {
			return new ResponseEntity<>("No Students",HttpStatus.NOT_FOUND);
		}
	}

	private StudentResponse toResponse(Student student) {
		School school = restTemplate.getForObject("http://SCHOOL-SERVICE/school/" + student.getSchoolId(), School.class);
		return new StudentResponse(
				student.getId(),
				student.getName(),
				student.getAge(),
				student.getGender(),
				school
		);
	}

}
