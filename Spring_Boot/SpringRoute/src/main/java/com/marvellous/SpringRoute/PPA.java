package com.marvellous.SpringRoute;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PPA {

    @GetMapping("PPA-Batch")
    public String displayPPA(){
        return "PPA is the foundation batch";
    }
}
