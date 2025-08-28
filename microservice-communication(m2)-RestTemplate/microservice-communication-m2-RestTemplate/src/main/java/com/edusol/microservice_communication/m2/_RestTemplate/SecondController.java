package com.edusol.microservice_communication.m2._RestTemplate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class SecondController {

    @Autowired(required = true)
    private RestTemplate restTemplate;


    @GetMapping("/second")
    public String  getHello(){
        String str=restTemplate.getForObject("http://localhost:7070/first",String.class);
        return  str+" ->  Second-Microservice-client";
    }
}
