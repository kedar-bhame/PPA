package com.Marvellous.SpringProject58_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CounterController
{
    @Autowired
    private CounterService counterService;
    @GetMapping("/count")
    public int getCount()
    {
        return counterService.incrementAndGet();
    }
}
