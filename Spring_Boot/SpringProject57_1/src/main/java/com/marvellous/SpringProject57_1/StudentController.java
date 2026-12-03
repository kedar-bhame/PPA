package com.marvellous.SpringProject57_1;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("students/")
public class StudentController {

    @GetMapping("hello")
    public String hello()
    {
        return "Welcome to Marvellous Student API";
    }
    @GetMapping("{id}")
    public String getId(@PathVariable int id)
    {
        return "Student id : "+id;
    }

}
