package com.marvellous.WithDepedencyInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop {
    @Autowired
    public Harddisk hobj;

    @Autowired
    public Ram robj;

    @GetMapping("purchaseLaptop")
    public String getLaptop()
    {
        return "Laptop contains : "+ hobj.getHarddisk() +" and " + robj.getRam();
    }

}
