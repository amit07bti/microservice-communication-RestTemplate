package com.edusol.microservice_communication.m1._RestTemplate;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class FirstController {


    @GetMapping("/first")
    public String getMessage(){
      return   "First-Microservice-client";
    }
}
