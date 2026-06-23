package com.demo.studentapp.service.impl;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import com.demo.studentapp.dto.StudentRequestDTO;
import com.demo.studentapp.dto.StudentResponseDTO;
import com.demo.studentapp.exception.StudentNotFoundException;
import com.demo.studentapp.model.Student;
import com.demo.studentapp.model.StudentStatus;
import com.demo.studentapp.repository.StudentRepository;
import com.demo.studentapp.service.StudentService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor 
public class StudentServiceImpl implements StudentService{

	private final StudentRepository studentRepository;
	
	@Override
	public StudentResponseDTO createStudent(StudentRequestDTO requestDTO) {
			if(studentRepository.existsByEmail(requestDTO.getEmail())) {
				throw new RuntimeException("Email Already Exists: "+requestDTO.getEmail());
			}
			
			Student student = Student.builder()
					.name(requestDTO.getName())
					.email(requestDTO.getEmail())
					.dateOfBirth(requestDTO.getDateOfBirth())
					.department(requestDTO.getDepartment())
					.status(requestDTO.getStatus())
					.build();
			Student saveStudent = studentRepository.save(student);
			return mapToResponseDTO(saveStudent);
	}

	@Override
	public StudentResponseDTO getStudentById(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        return mapToResponseDTO(student);
	}

	@Override
	public List<StudentResponseDTO> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
	}

	@Override
	public StudentResponseDTO updateStudent(Long id, StudentRequestDTO requestDTO) {
        Student existingStudent = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));

        // Check if email is being changed and already taken by another student
        if (!existingStudent.getEmail().equals(requestDTO.getEmail())
                && studentRepository.existsByEmail(requestDTO.getEmail())) {
            throw new RuntimeException("Email already exists: " + requestDTO.getEmail());
        }

        existingStudent.setName(requestDTO.getName());
        existingStudent.setEmail(requestDTO.getEmail());
        existingStudent.setDateOfBirth(requestDTO.getDateOfBirth());
        existingStudent.setDepartment(requestDTO.getDepartment());
        existingStudent.setStatus(requestDTO.getStatus());

        Student updatedStudent = studentRepository.save(existingStudent);
        return mapToResponseDTO(updatedStudent);
	}

	public StudentResponseDTO patchStudent(Long id, StudentRequestDTO requestDTO) {
	    Student existingStudent = studentRepository.findById(id)
	            .orElseThrow(() -> new StudentNotFoundException(id));

	    // Functional null checking using Optional
	    Optional.ofNullable(requestDTO.getName()).ifPresent(existingStudent::setName);
	    Optional.ofNullable(requestDTO.getDateOfBirth()).ifPresent(existingStudent::setDateOfBirth);
	    Optional.ofNullable(requestDTO.getDepartment()).ifPresent(existingStudent::setDepartment);
	    Optional.ofNullable(requestDTO.getStatus()).ifPresent(existingStudent::setStatus);

	    // Handle Email update with unique check
	    Optional.ofNullable(requestDTO.getEmail()).ifPresent(email -> {
	        if (!existingStudent.getEmail().equals(email) && studentRepository.existsByEmail(email)) {
	            throw new RuntimeException("Email already exists: " + email);
	        }
	        existingStudent.setEmail(email);
	    });

	    Student updatedStudent = studentRepository.save(existingStudent);
	    return mapToResponseDTO(updatedStudent);
	}	
	
	@Override
	public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
        studentRepository.delete(student);
		
	}

	@Override
	public List<StudentResponseDTO> getStudentsByDepartment(String department) {
        return studentRepository.findByDepartment(department)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
	}

	@Override
	public List<StudentResponseDTO> getStudentsByStatus(StudentStatus status) {
        return studentRepository.findByStatus(status)
                .stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
	}

	@Override
	public List<StudentResponseDTO> findByDepartmentAndStatus(String department, StudentStatus status) {
	    return studentRepository.findAll().stream()
	            // Filter by department if the parameter is provided
	            .filter(student -> !StringUtils.hasText(department) || student.getDepartment().equalsIgnoreCase(department))
	            // Filter by status if the parameter is provided
	            .filter(student -> status == null || student.getStatus() == status)
	            // Map and collect to DTO
	            .map(this::mapToResponseDTO)
	            .collect(Collectors.toList());
	}	
	
    // Helper method: map Student entity -> StudentResponseDTO
    private StudentResponseDTO mapToResponseDTO(Student student) {
        return StudentResponseDTO.builder()
                .id(student.getId())
                .name(student.getName())
                .email(student.getEmail())
                .dateOfBirth(student.getDateOfBirth())
                .department(student.getDepartment())
                .status(student.getStatus())
                .createdAt(student.getCreatedAt())
                .updatedAt(student.getUpdatedAt())
                .build();
    }

}
