package com.example.kafkaConsumer.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api")
public class KafkaController {

    @GetMapping("/hi")
    public String hello(){
        return "Hello";
    }


    @GetMapping("/hello")
    public String gretting(){
        return "Welcome";
    }

}
