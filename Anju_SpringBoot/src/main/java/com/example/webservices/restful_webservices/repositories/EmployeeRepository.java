package com.example.webservices.restful_webservices.repositories;

import org.springframework.boot.autoconfigure.data.jpa.JpaRepositoriesAutoConfiguration;
import org.springframework.data.jpa.repository.support.SimpleJpaRepository;

import com.example.webservices.restful_webservices.entities.EmployeeEntity;

import jakarta.persistence.EntityManager;
import jakarta.persistence.Id;
//class name of entity and its id type
public class EmployeeRepository extends SimpleJpaRepository<EmployeeEntity,Long>{

	public EmployeeRepository(Class<EmployeeEntity> domainClass, EntityManager entityManager) {
		super(domainClass, entityManager);

	}
	

}
