package com.example.revision;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RevisionDay1 {
    @GetMapping("/")
    public String hello(){
        return "This is the first line";
    }
    @GetMapping("/me")
    public String name(){
        return "My name is Rishabh";
    }
    @GetMapping("/hostel")
    public String hostel(){
        return "Hostel is I-Block";
    }
    @GetMapping("/num")
    public int num(){
        return 12345;
    }
}