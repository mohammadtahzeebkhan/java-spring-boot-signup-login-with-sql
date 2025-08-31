package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;

@RestController
public class HelloController {


    private HelloService(){
        this.sayHello("sameer");
    };

    @GetMapping("/login")
    public String sayHello() {
        return helloService.sayHello("Tahzeeb khan");
    }
}
