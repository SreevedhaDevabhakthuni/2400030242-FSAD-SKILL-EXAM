package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Restaurant;
import com.klef.fsad.exam.repository.RestaurantRepository;

@Service
public class RestaurantServiceImpl implements RestaurantService
{

    @Autowired
    private RestaurantRepository repository;

    @Override
    public String addRestaurant(Restaurant restaurant) 
    {
        repository.save(restaurant);
        return "Restaurant Added Successfully";
    }

	@Override
	public List<Restaurant> displayAllRestaurants() {
		return repository.findAll();
	}
}