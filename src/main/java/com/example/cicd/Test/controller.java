package com.example.cicd.Test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
public class controller {

    @GetMapping("/all")
    public String getuser(){
        return "This is for testing";
    }
}
