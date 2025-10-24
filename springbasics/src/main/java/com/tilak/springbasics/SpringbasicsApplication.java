package com.tilak.springbasics;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class SpringbasicsApplication {

	public static void main(String[] args) {
//		SpringApplication.run(SpringbasicsApplication.class, args);
		//without spring we used to create objects for all the dependend class manually
//		Dev1 obj=new Dev1();
//		obj.greet1();
		
		//Dependency Injection
		ApplicationContext context=SpringApplication.run(SpringbasicsApplication.class, args);
		Dev1 obj=context.getBean(Dev1.class);
		obj.greet1();

		
		// still you'll get no such bean exception
		//spring won't create objects for alll the classes we use
		//we need to let spring know what classes requires dependency injection using annotations above the class
		// @Component annotation is used for that
		
		// --- after adding annotation -> works.
		
		
	}

}
