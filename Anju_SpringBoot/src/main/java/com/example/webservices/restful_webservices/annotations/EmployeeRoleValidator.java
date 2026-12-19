package com.example.webservices.restful_webservices.annotations;

import java.util.*;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class EmployeeRoleValidator implements ConstraintValidator<EmployeeRoleValidation, String> {

	@Override
	public boolean isValid(String inputRole, ConstraintValidatorContext context) {
		List<String> roles=List.of("User","admin");
		return roles.contains(inputRole);
		
		
	}

}
