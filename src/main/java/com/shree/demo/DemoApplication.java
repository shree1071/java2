
package com.shree.demo;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(DemoApplication.class, args);
		dev obj=context.getBean(dev.class);
		obj.build();
		computer obj1=context.getBean(computer.class);
		obj1.build();
	}

	public static class Dec
	{
	}
}