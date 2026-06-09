package com.firstProject.divyan.springboot1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Springboot1Application implements CommandLineRunner {
	 NotificationService notificationServiceObj;


	public Springboot1Application(NotificationService notificationServiceObj ){//Construction DI --dependency injection 
		this.notificationServiceObj= notificationServiceObj;
	}
	@Autowired   // <-- Tells Spring to automatically inject the bean instance here
	
	 paymentService paymentServiceobj;

	 @Autowired   // <-- Tells Spring to automatically inject the bean instance here
	
	 paymentService paymentServiceobj1;
	 
	

	public static void main(String[] args) {
		SpringApplication.run(Springboot1Application.class, args);
		System.out.println("hello");

	}
	@Override
	public void run(String...args)throws Exception{

		System.out.println(paymentServiceobj.hashCode());
		System.out.println(paymentServiceobj1.hashCode());

		paymentServiceobj.pay();
		paymentServiceobj1.pay();

		//notificationServiceObj= new SmsNotificationService();
		notificationServiceObj.send("hello");

		
	}

}
