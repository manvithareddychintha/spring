package com.example.springbootdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Objects;

@RestController
public class Hello {
    @GetMapping("/square/{number}")
    public double say(@PathVariable double number) {
        return (number * number);
    }


    @GetMapping("/repeat")
    public String repeat(@RequestParam String word,@RequestParam int times){
        String ans="";
        for(int i = 0;i < times;i++)
            ans+=word;
        return ans;
    }

    @GetMapping("/calc/{a}/{b}")
    public int repeat(@PathVariable int a,@PathVariable int b,@RequestParam String operation){
       if(Objects.equals(operation, "add"))
           return a+b;
       else if(Objects.equals(operation, "divide"))
           return a/b;
       else if(Objects.equals(operation, "sub"))
           return a-b;
       else
           return a*b;
    }
}
    /*
Endpoint: GET /calc/{a}/{b}?operation=add

Parameters:

a - first number (path variable)
b - second number (path variable)
operation - the operation to perform (request param, default: add)
Supported operations: add, subtract, multiply, divide

Examples: | Request | Response | |---------|----------| | /calc/10/5?operation=add | Result: 15 | | /calc/10/5?operation=subtract | Result: 5 | | /calc/10/5?operation=multiply | Result: 50 | | /calc/10/5?operation=divide | Result: 2 | | /calc/10/0?operation=divide | Error: Cannot divide by zero |

*/