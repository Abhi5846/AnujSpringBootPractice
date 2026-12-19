package com.example.webservices.restful_webservices.dto;
//DTO->Data Transfer Object
import java.time.LocalDate;

import org.antlr.v4.runtime.misc.NotNull;

import com.example.webservices.restful_webservices.annotations.EmployeeRoleValidation;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeDTO {
	
	
	private long id;
	@Max(value = 100,message="age should not be greager than 100")
	@Min(value = 10,message = "age should not be less than 10")
	@Positive
	
	private Integer age;
	//@NotNull(message="Required field in Employeer: name")
	@NotBlank(message="Name of the employee should not be blanck")
	//@NotEmpty(message="name should not be empty")
	//@Size(message="size should not be greater than 10")
	@Size(min = 2,max = 10,message = "size should not be greater than 10")
	
	
	private String name;
	@Email(message = "email should be valid")
	
	private String email;
	@NotBlank(message = "role of employeee cannot be blank")
	//@Pattern(regexp = "^(ADMIN | USER)$",message = "role should be either admin or user")
	//this is an eg of regular expression which starts with ^ and ends with $
	@EmployeeRoleValidation
	//this is the custom validation that we have used so far
	private String role;
	@NotNull()
	@Positive(message = "cannot be neg")
	
	private Integer salary;
	
	
	private LocalDate dateOfJoining;
	//jackson tries to serialize and deserialize data from json to java object
	//isactive is trying to convert into data to json string and then back to java obj
	
	@JsonProperty("isActive")
	//inside jason also data will be inactive state
	private Boolean isActive;
	
	
//	public long getId() {
//		return id;
//	}
//	public void setId(long id) {
//		this.id = id;
//	}
//	public EmployeeDTO() {
//		
//	}
//	public EmployeeDTO(long id, Integer age, String name, String email, LocalDate dateOfJoining, Boolean isActive) {
//		super();
//		this.id = id;
//		this.age = age;
//		this.name = name;
//		this.email = email;
//		this.dateOfJoining = dateOfJoining;
//		this.isActive = isActive;
//	}
//	public Integer getAge() {
//		return age;
//	}
//	public void setAge(Integer age) {
//		this.age = age;
//	}
//	public String getName() {
//		return name;
//	}
//	public void setName(String name) {
//		this.name = name;
//	}
//	public String getEmail() {
//		return email;
//	}
//	public void setEmail(String email) {
//		this.email = email;
//	}
//	public LocalDate getDateOfJoining() {
//		return dateOfJoining;
//	}
//	public void setDateOfJoining(LocalDate dateOfJoining) {
//		this.dateOfJoining = dateOfJoining;
//	}
//	public Boolean getIsActive() {
//		return isActive;
//	}
//	public void setIsActive(Boolean isActive) {
//		this.isActive = isActive;
//	}

}
