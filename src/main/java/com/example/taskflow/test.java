package com.example.taskflow;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin(origins = "*")
public class test {

    @GetMapping("/hello")
    public String sayHello(){
        return "Hello! My backend is working man";
    }

    
}