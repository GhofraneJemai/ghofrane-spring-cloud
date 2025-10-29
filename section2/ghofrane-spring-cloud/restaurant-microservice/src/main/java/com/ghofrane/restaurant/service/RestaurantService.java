package com.ghofrane.restaurant.service;

import com.ghofrane.restaurant.dto.RestaurantDto;

public interface RestaurantService {

    RestaurantDto getRestaurantByNom(String nom);
    RestaurantDto getRestaurantById(Long id);

}
