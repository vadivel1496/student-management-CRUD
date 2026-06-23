package com.demo.studentapp.service;

import java.util.List;

import com.demo.studentapp.dto.StudentRequestDTO;
import com.demo.studentapp.dto.StudentResponseDTO;
import com.demo.studentapp.model.StudentStatus;

public interface StudentService {
	
	StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO);
	
	StudentResponseDTO getStudentById(Long id);
	
    List<StudentResponseDTO> getAllStudents();

    StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO);

    void deleteStudent(Long id);

    List<StudentResponseDTO> getStudentsByDepartment(String department);

    List<StudentResponseDTO> getStudentsByStatus(StudentStatus status);
    
	List<StudentResponseDTO> findByDepartmentAndStatus(String department, StudentStatus status);

	StudentResponseDTO patchStudent(Long id, StudentRequestDTO requestDTO);

}
