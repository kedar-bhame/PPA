package com.marvellous.SpringProject57_1;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;

@RestController

public class Inventory {

    @GetMapping("products")
    public String getProducts()
    {
        return " 'laptop', 'Mobile'";
    }

    @PostMapping("products")
    public String pushproducts()
    {
        return "Product created";
    }

    @PutMapping("products/{id}")
    public String putproducts(@PathVariable Long id)
    {
        return "product updated with id : "+id;
    }

    @DeleteMapping("products/{id}")
    public String deleteproducts(@PathVariable Long id)
    {
        return "product deleted with id : "+id;
    }

}
