package com.example.springbootdemo.configuration;

import com.example.springbootdemo.models.pet.Dog;
import com.example.springbootdemo.models.pet.Person;
import com.example.springbootdemo.models.pet.Zebra;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfiguration {

    @Bean
    public Dog dog(){ return new Dog();}

    @Bean
    public Zebra zebra(){return new Zebra();}

    @Bean
    public Person person(@Autowired Dog dog){
        return new Person("Thomas",dog);
    }
}
