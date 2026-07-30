package com.finance.frauddetection;

import ch.qos.logback.core.net.SyslogOutputStream;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FrauddetectionApplication {

	public static void main(String[] args) {

        ApplicationContext context = SpringApplication.run(FrauddetectionApplication.class, args);
//        System.out.println("Spring beans in the application context");
//        String[] beanNames = context.getBeanDefinitionNames();
//        for (String beanName : beanNames){
//            System.out.println(beanName);
//        }
//        System.out.println("Total beans : " + beanNames.length);
	}

}
