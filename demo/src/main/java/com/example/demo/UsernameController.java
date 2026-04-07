package com.example.demo;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class UsernameController {
    @GetMapping("/")
    public String getMethodName(@RequestParam String param) {
        return new String();
    }
    public String Username(){
        String [] user1 = "Hello";
        
    }
    
    
}
