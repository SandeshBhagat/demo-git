package com.java.demogit;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/")
public class HealthController {

    @GetMapping
    public String hello(){
        return "Hello Git pull";
    }

    @GetMapping("getName")
    public String getName(){
        System.out.println("This is dev branch, And want to PR");
        return "Hello Shaun stash";
    }
}
