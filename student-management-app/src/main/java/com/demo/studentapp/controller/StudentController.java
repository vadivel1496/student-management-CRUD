package com.demo.studentapp.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.demo.studentapp.dto.StudentRequestDTO;
import com.demo.studentapp.dto.StudentResponseDTO;
import com.demo.studentapp.model.StudentStatus;
import com.demo.studentapp.service.StudentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
	
	private final StudentService studentService;
	
	//POST /api/students - Create a new student
	@PostMapping
	public ResponseEntity<StudentResponseDTO> createStudent(@Valid @RequestBody StudentRequestDTO requestDTO){
	
			StudentResponseDTO response = studentService.createStudent(requestDTO);
			return new ResponseEntity<>(response, HttpStatus.CREATED);
	}
	
	// GET /api/students — Get all students
	@GetMapping
	public ResponseEntity<List<StudentResponseDTO>> getAllStudents(){
		List<StudentResponseDTO> students = studentService.getAllStudents();
		return ResponseEntity.ok(students);
	}

    // GET /api/students/{id} — Get student by ID
    @GetMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> getStudentById(@PathVariable Long id) {
        StudentResponseDTO student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

    // PUT /api/students/{id} — Update student
    @PutMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> updateStudent(@PathVariable Long id,@Valid @RequestBody StudentRequestDTO requestDTO) {
        StudentResponseDTO updated = studentService.updateStudent(id, requestDTO);
        return ResponseEntity.ok(updated);
    }
    
    // PATCH /api/students/{id} — Update student
    @PatchMapping("/{id}")
    public ResponseEntity<StudentResponseDTO> patchStudent(@PathVariable Long id, @RequestBody StudentRequestDTO requestDTO){
    	StudentResponseDTO updated = studentService.patchStudent(id,requestDTO);
    	return ResponseEntity.ok(updated);
    }

    // DELETE /api/students/{id} — Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Student deleted successfully with id: " + id);
    }

    // GET /api/students/department/{department} — Filter by department
    @GetMapping("/department/{department}")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByDepartment(@PathVariable String department) {
        List<StudentResponseDTO> students = studentService.getStudentsByDepartment(department);
        return ResponseEntity.ok(students);
    }

    // GET /api/students/status/{status} — Filter by status
    @GetMapping("/status/{status}")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByStatus(@PathVariable StudentStatus status) {
        List<StudentResponseDTO> students = studentService.getStudentsByStatus(status);
        return ResponseEntity.ok(students);
    }
    
    // GET /api/students/filter/{department},{status} — Filter by department and status
    @GetMapping("/filter/{department},{status}")
    public ResponseEntity<List<StudentResponseDTO>> getStudentsByDepartmentAndStatus(@PathVariable String department,@PathVariable StudentStatus status) {
        
        List<StudentResponseDTO> students = studentService.findByDepartmentAndStatus(department, status);
        return ResponseEntity.ok(students);
    }
    
 // GET /api/students/filter/{department},{status} — Filter by department and status using @RequestParam
    @GetMapping("/filter")
    public ResponseEntity<List<StudentResponseDTO>> getFindByDepartmentAndStatus(@RequestParam(required = false) String department,@RequestParam(required = false) StudentStatus status) {
        
        List<StudentResponseDTO> students = studentService.findByDepartmentAndStatus(department, status);
        return ResponseEntity.ok(students);
    }
}
