package com.shree.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary

public class desktop implements  computer{
    public void build(){

        System.out.println("you are using laptop");

    }
}
