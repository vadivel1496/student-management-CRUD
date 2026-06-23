package com.demo.studentapp.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.demo.studentapp.model.StudentStatus;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO {

    private Long id;
    private String name;
    private String email;
    private LocalDate dateOfBirth;
    private String department;
    private StudentStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
