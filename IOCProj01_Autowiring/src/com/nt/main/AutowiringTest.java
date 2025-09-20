package com.nt.main;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.nt.config.AppConfig;
import com.nt.sbeans.WishMessageGenerator;

public class AutowiringTest {

	public static void main(String[] args) {		
		//create IOC container
		AnnotationConfigApplicationContext ctx = new AnnotationConfigApplicationContext(AppConfig.class);
		
		//get Target spring bean class obj ref
		WishMessageGenerator generate = ctx.getBean("wmg",WishMessageGenerator.class);
		
		//invoke the b.method
		String msg = generate.generateMessage("Sara");
		//display the result
		System.out.println("Result: "+msg);
		
		//close the container
		ctx.close();

	}
}
