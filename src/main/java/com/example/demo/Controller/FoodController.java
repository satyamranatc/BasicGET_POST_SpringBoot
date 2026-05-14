package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Models.FoodItems;
import com.example.demo.Repo.FoodRepo;

@RestController
@CrossOrigin("*")
public class FoodController 
{

    @Autowired
    private FoodRepo repo;

    @GetMapping("/api/food")
    public List getFood()
    {
        List list = repo.findAll();
        return list;
    }

    @PostMapping("/api/food")
    public String postFood(@RequestBody FoodItems newItem)
    {
        repo.save(newItem);
        return "success";
    }
    
}
