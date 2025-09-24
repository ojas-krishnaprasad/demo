package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class TestController {

    @Autowired
    public RestTemplate restTemplate;

    @GetMapping("/test-library")
    public void testLibrary() {

        restTemplate.getForObject("http://localhost:8080/test", String.class);

    }
}
