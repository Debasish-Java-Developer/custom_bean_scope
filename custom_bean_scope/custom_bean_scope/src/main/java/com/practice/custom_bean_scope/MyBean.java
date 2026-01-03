package com.practice.custom_bean_scope;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("thread")
public class MyBean {
    public MyBean() {
        System.out.println("MyBean created: " + this);
    }
}