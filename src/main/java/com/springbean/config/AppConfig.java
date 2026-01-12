package com.springbean.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.springbean.pojo.Student;


@Configuration
public class AppConfig {
	@Bean("student")
	public Student createBean() {							
			Student student= new Student();				// Spring creates a Student object
			student.setRollNo(11);						// Stores it in the ApplicationContext
			student.setName("xyz");						//Injects it wherever needed using @Autowired
		return student;
	}
}



//@Configuration		 this mark class which is responsible for creating bean
// or @Configuration is used to define a class that provides Spring bean definitions.



//------------------------------------------------------------------------------------------

//What @Configuration does
//@Configuration tells Spring:
		//“This class contains bean configuration methods. Use it to create and manage objects in the Spring container.”
//Only classes marked with @Configuration (or similar) are scanned for @Bean methods.

//------------------------------------------------------------------------------------------


//What @Bean does

//@Bean tells Spring:-
//“Call this method, take the returned object, and manage it as a Spring bean.”