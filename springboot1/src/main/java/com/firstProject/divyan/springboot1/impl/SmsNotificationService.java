package com.firstProject.divyan.springboot1.impl;

import org.springframework.stereotype.Component;

import com.firstProject.divyan.springboot1.NotificationService; 
// Best practice: add this so Spring can find it


@Component
public class SmsNotificationService implements NotificationService{
    
    @Override
    public void send(String message){
        System.out.println("Sms sending..."+message);
    }
    
}
 