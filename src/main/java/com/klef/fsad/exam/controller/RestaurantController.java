package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.entity.Restaurant;
import com.klef.fsad.exam.service.RestaurantService;

@RestController
@RequestMapping("restaurantapi")
public class RestaurantController 
{
    @Autowired
    private RestaurantService service;

    @GetMapping("/")
    public String home()
    {
        return "Rest API Restaurant Module";
    }

    @PostMapping("/add")
    public ResponseEntity<String> addRestaurant(@RequestBody Restaurant r)
    {
        String output = service.addRestaurant(r);
        return ResponseEntity.status(201).body(output);
    }

    @GetMapping("/displayall")
    public ResponseEntity<List<Restaurant>> displayRestaurants()
    {
        List<Restaurant> restaurantList = service.displayAllRestaurants();
        
        return ResponseEntity.ok().body(restaurantList);
    }
}