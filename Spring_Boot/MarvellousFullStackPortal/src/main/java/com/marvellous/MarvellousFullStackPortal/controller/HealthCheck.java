package com.marvellous.MarvellousFullStackPortal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheck {

    @GetMapping("Check")
    public String Check()
    {
        return "Marvellous Full Stack Portal is Live";
    }

}
