package com.klef.fsad.exam.service;

import java.util.List;
import com.klef.fsad.exam.entity.Restaurant;

public interface RestaurantService 
{
    public String addRestaurant(Restaurant restaurant);
    public List<Restaurant> displayAllRestaurants();
}