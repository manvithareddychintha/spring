package com.example.springbootdemo.models.pet;

public class Dog implements Pet{
    @Override
    public void feed(){
        System.out.printf("Dog feeding");
    }
}
