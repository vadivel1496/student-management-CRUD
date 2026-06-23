package com.demo.studentapp.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students_tb")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long  id;
	
	 @Column(nullable = false)
	private String name;
	
	 @Column(nullable = false, unique = true)
	private String email;
	 
	 @Column(nullable = false) 
	private String department;
	 
	 @Column(name = "date_of_birth")
	private LocalDate dateOfBirth;
	 
	    @Enumerated(EnumType.STRING)
	    @Column(nullable = false)
	    private StudentStatus status;
	 
	 @Column(name = "created_at", updatable = false, columnDefinition = "DATETIME(0)")
	private LocalDateTime createdAt;
	 
	 @Column(name = "updated_at", columnDefinition = "DATETIME(0)")
	private LocalDateTime updatedAt;
	 
	    @PrePersist
	    protected void onCreate() {
	        this.createdAt = LocalDateTime.now().withNano(0);
	        this.updatedAt = LocalDateTime.now().withNano(0);
	    }

	    @PreUpdate
	    protected void onUpdate() {
	        this.updatedAt = LocalDateTime.now().withNano(0);
	    }
}
