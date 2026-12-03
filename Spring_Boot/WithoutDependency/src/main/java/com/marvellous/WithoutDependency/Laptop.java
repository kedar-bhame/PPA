package com.marvellous.WithoutDependency;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop {
    //Composition
    public Harddisk hobj;
    public Ram robj;

    public Laptop(){
        this.hobj = new Harddisk();
        this.robj = new Ram();
    }

    @GetMapping("Laptop")
    public String getLaptop(){
        return  "Laptop contains space "+ hobj.getHarddisk()+ " and "+ robj.getRam();
    }
}
