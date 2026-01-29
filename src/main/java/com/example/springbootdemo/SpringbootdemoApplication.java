package com.example.springbootdemo;

import com.example.springbootdemo.configuration.AppConfiguration;
import com.example.springbootdemo.models.pet.Person;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

@SpringBootApplication
public class SpringbootdemoApplication {

	public static void main(String[] args) {

        SpringApplication.run(SpringbootdemoApplication.class, args);

        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfiguration.class);
        Person p = context.getBean(Person.class);
        p.pet.feed();
	}

}
