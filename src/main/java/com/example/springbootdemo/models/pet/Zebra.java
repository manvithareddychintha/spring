package com.example.springbootdemo.models.pet;

public class Zebra implements Pet{
    @Override
    public void feed(){
        System.out.printf("Zebra feeding");
    }
}
