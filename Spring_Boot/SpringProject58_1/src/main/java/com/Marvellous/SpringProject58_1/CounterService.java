package com.Marvellous.SpringProject58_1;

import org.springframework.stereotype.Component;

@Component
public class CounterService
{
    private int counter = 0;
    public int incrementAndGet()
    {
        counter++;
        return counter;
    }
}
