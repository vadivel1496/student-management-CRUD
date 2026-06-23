package com.demo.studentapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.demo.studentapp.model.Student;
import com.demo.studentapp.model.StudentStatus;

public interface StudentRepository extends JpaRepository<Student, Long>{

	Optional<Student> findByEmail(String email);
	List<Student> findByDepartment(String dept);
	List<Student> findByStatus(StudentStatus status);
	List<Student> findByDepartmentAndStatus(String department, StudentStatus status);
	boolean existsByEmail(String email);
}
