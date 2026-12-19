package com.example.webservices.restful_webservices.entities;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
//Lambok is used to define all these below annotations without writting any code.
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

//to tell the hibernate to convert this java class into table of database
// basic difference betweeen entity and DTO is that DTOs are designed for data transfer, focusing on minimizing data and 
//encapsulating only what's necessary.
//Entities represent the actual database structure and are used for persistence operations.
public class EmployeeEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	//is used in case of incremental database For example, 
//	in some databases, this might result in an auto-incremented column, while in others, it could use a sequence
//	or table-based generation.
	private long id;
	private Integer age;
	private String name;
	private String email;
	private LocalDate dateOfJoining;
	private Boolean isActive;
//	public EmployeeEntity(long id, Integer age, String name, String email, LocalDate dateOfJoining, Boolean isActive) {
//		super();
//		this.id = id;
//		this.age = age;
//		this.name = name;
//		this.email = email;
//		this.dateOfJoining = dateOfJoining;
//		this.isActive = isActive;
//	}
	

}
