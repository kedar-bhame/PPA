package com.marvellous.WithDepedencyInjection;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop {

    public Harddisk hobj;

    public Ram robj;

    @Autowired
    public Laptop(Harddisk h, Ram r)
    {
        this.hobj = h;
        this.robj = r;
    }
    @GetMapping("purchaseLaptop")
    public String getLaptop()
    {
        return "Laptop contains : "+ hobj.getHarddisk() +" and " + robj.getRam();
    }

}
