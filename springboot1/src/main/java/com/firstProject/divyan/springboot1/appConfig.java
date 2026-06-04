package com.firstProject.divyan.springboot1;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
@Configuration
public class appConfig {

    @Bean
    @Scope("prototype")
     public paymentService paymentService(){
        return new paymentService();

    }
    
    

    
}
