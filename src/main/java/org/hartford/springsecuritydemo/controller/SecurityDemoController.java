package org.hartford.springsecuritydemo.controller;

import org.hartford.springsecuritydemo.model.MyUser;
import org.hartford.springsecuritydemo.service.MyUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping
public class SecurityDemoController {
    @Autowired
    private MyUserService myUserService;


    @GetMapping("/public/hello")
    public String hello() {
        return "Hello, World!";
    }

    @PostMapping("/public/add")
    public MyUser addUser(@RequestBody MyUser myUser){
        return myUserService.addUser(myUser);
    }



}
