package com.example.ticketing;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TicketingApplication {
    public static void main(String[] args) {
         SpringApplication.run(TicketingApplication.class, args);
        System.out.println("티켓팅 애플리케이션 시작");
    }
}
