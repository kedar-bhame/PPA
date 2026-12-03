package com.marvellous.SpringProject57_1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class InfoController {

    @Autowired
    MessageService msg;

    @GetMapping("Info")
    public String getinfo()
    {
        return msg.getmessage();
    }
}
