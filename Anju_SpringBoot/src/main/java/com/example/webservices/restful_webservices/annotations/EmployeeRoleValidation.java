package com.example.webservices.restful_webservices.annotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

//this idea we are getting from looking at the already defined annotations in java to define our own custom annotations
@Retention(RetentionPolicy.RUNTIME)
//this will ensure on which type this annotation is valid
@Target({ElementType.FIELD,ElementType.PARAMETER})
//only valid in this class
//this class is passed into constraint for annotation using constraint validator interface
@Constraint(validatedBy = {EmployeeRoleValidator.class})



public @interface EmployeeRoleValidation {
	String message() default "Role of Employee should be USER or ADMIN";

	Class<?>[] groups() default { };

	Class<? extends Payload>[] payload() default { };

}
