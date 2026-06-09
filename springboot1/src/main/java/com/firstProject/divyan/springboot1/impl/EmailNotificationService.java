package com.firstProject.divyan.springboot1.impl;
import org.springframework.stereotype.Component;

import com.firstProject.divyan.springboot1.NotificationService; 


@Component
public class EmailNotificationService implements NotificationService {
    
    @Override
    public void send(String message){
        System.out.println("Email sending..."+message);
    }
    
}
