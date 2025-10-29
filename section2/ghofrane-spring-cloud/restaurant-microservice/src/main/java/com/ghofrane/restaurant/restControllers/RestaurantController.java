package com.ghofrane.restaurant.restControllers;


import com.ghofrane.restaurant.dto.RestaurantDto;
import com.ghofrane.restaurant.service.RestaurantService;
import lombok.AllArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/restaurants")
@AllArgsConstructor
public class RestaurantController {

    private RestaurantService service;

    @GetMapping("{nom}")
    public ResponseEntity<RestaurantDto> getRestaurantByNom(@PathVariable("nom") String nom) {
        return new ResponseEntity<>(service.getRestaurantByNom(nom), HttpStatus.OK);
    }

    @GetMapping("id/{id}")
    public ResponseEntity<RestaurantDto> getRestaurantById(@PathVariable("id") Long id) {
        RestaurantDto restaurant = service.getRestaurantById(id);
        if (restaurant != null) {
            return new ResponseEntity<>(restaurant, HttpStatus.OK);
        } else {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
}
