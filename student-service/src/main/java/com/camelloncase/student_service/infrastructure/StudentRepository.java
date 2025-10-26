package com.camelloncase.student_service.infrastructure;

import com.camelloncase.student_service.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {
	Optional<Student> findByNameIgnoreCase(String name);
}
