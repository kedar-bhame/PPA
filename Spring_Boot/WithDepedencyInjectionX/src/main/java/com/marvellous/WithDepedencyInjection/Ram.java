package com.marvellous.WithDepedencyInjection;

import org.springframework.stereotype.Component;

@Component
public class Ram {
    public String getRam()
    {
        return "Ram of 8GB";
    }
}
