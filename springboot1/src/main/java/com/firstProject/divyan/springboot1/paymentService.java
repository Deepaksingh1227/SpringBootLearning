package com.firstProject.divyan.springboot1;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class paymentService {
    public void pay() {
        System.out.println("payment done");
    }

    
    @PostConstruct
    public void afterInit(){
        System.out.println("before payment");

    }


    @PreDestroy
    public void beforDestroy(){
        System.out.println(" Payment is done");

    }
}
