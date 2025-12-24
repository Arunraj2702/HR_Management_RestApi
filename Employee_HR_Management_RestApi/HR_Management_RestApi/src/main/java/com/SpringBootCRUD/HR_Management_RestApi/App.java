package com.SpringBootCRUD.HR_Management_RestApi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {
        "com.SpringBootCRUD.HR_Management_RestApi",
        "controller",
        "model"
})
public class App {

    public static void main(String[] args) {
        System.out.println("SpringBoot Started Successfully..!!");
        SpringApplication.run(App.class, args);
    }
}
