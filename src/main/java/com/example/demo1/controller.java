package com.example.demo1;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class controller {

    public Calculator ca;
    @PostMapping("/createAccount")
    public int createAccount(@RequestParam int a,@RequestParam int b){
            return ca.add(a,b);
    }

    @PostMapping("/login")
    public String login(){
        return "ghjk";
    }
}
