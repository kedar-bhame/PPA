package com.marvellous.WithDepedencyInjection;

import org.springframework.stereotype.Component;

@Component
public class Harddisk {
    public String getHarddisk()
    {
        return "Hardisk of 512GB";
    }
}
