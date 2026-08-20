package com.shree.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component

public class laptop implements  computer{
    public void build(){
        System.out.println("you are using laptop");
    }
}
