package com.example.webservices.restful_webservices.configs;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;

//this class is made to create a bean for model mapper as everytime we want to convert entity to dto we will
//have to make an obj of model mapper so to avoid it we are using config class.

public class MapperConfig {
	@Bean
	public ModelMapper getModelMapper() {
		return new ModelMapper();
	}

}
