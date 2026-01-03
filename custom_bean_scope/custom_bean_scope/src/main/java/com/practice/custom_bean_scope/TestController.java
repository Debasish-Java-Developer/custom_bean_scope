package com.practice.custom_bean_scope;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @Autowired
    private MyBean myBean;
    @GetMapping("/test")
    public String testScope() {
        return "Bean HashCode: " + myBean.hashCode();
    }
}