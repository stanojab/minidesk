package com.minidesk.backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/hello")
    public String hello(){
        return "Hello";
    }
    @GetMapping("/hello/info")
    public AppInfo info(){
        return new AppInfo("miniDeskCourse","1.0.1",4);
    }
}
