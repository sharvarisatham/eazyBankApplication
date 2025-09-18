package com.practice.eazyBank.eazyBankApplication.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class WelcomeController {

    @GetMapping("/welcome")
    public String welcomeMessage(){

        return "Welcome to Spring security practice example";
    }
}
