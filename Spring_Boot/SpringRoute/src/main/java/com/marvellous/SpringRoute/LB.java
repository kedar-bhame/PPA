package com.marvellous.SpringRoute;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LB {

    @GetMapping("LB-Batch")
    public String displayLB(){
        return "LB is Programming Oriented batch";
    }
}
