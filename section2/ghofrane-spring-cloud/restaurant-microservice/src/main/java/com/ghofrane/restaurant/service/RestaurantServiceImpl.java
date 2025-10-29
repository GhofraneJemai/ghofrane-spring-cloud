package com.ghofrane.restaurant.service;


import com.ghofrane.restaurant.dto.RestaurantDto;
import com.ghofrane.restaurant.entities.Restaurant;
import com.ghofrane.restaurant.repos.RestaurantRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class RestaurantServiceImpl implements RestaurantService {

    private RestaurantRepository repo;

    @Override
    public RestaurantDto getRestaurantByNom(String nom) {
        Restaurant rest = repo.findByNomRestaurant(nom);
        return new RestaurantDto(
                rest.getIdRestaurant(),
                rest.getNomRestaurant(),
                rest.getAdresseRestaurant(),
                rest.getDateOuverture(),
                rest.getEmail(),
                rest.getNomType()
        );
    }
    @Override
    public RestaurantDto getRestaurantById(Long id) {
        Restaurant rest = repo.findById(id).orElse(null);
        if (rest == null) return null;

        return new RestaurantDto(
                rest.getIdRestaurant(),
                rest.getNomRestaurant(),
                rest.getAdresseRestaurant(),
                rest.getDateOuverture(),
                rest.getEmail(),
                rest.getNomType()
        );
    }

}