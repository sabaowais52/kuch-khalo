package com.owais.food.service.impl;

import com.owais.food.entity.Restaurant;
import com.owais.food.entity.User;
import com.owais.food.enums.Role;
import com.owais.food.repository.RestaurantRepository;
import com.owais.food.repository.UserRepository;
import com.owais.food.service.RestaurantService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RestaurantServiceImpl implements RestaurantService {

    private final RestaurantRepository restaurantRepository;
    private final UserRepository userRepository;

    public RestaurantServiceImpl(RestaurantRepository restaurantRepository,
            UserRepository userRepository) {
        this.restaurantRepository = restaurantRepository;
        this.userRepository = userRepository;
    }

    @Override
    public Restaurant createRestaurant(Restaurant restaurant, String ownerEmail) {

        User owner = userRepository.findByEmail(ownerEmail)
                .orElseThrow(() -> new RuntimeException("Owner not found"));

        if (owner.getRole() != Role.RESTAURANT_OWNER) {
            throw new RuntimeException("Only RESTAURANT_OWNER can create restaurants");
        }

        restaurant.setOwner(owner);
        return restaurantRepository.save(restaurant);
    }

    @Override
    public List<Restaurant> getAllRestaurants() {
        return restaurantRepository.findAll();
    }

    @Override
    public Restaurant getRestaurantById(Long id) {
        return restaurantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Restaurant not found"));
    }

    @Override
    public Restaurant updateRestaurant(Long id, Restaurant updatedRestaurant) {

        Restaurant existing = getRestaurantById(id);

        existing.setName(updatedRestaurant.getName());
        existing.setDescription(updatedRestaurant.getDescription());
        existing.setAvailable(updatedRestaurant.isAvailable());

        return restaurantRepository.save(existing);
    }

    @Override
    public void deleteRestaurant(Long id) {
        if (!restaurantRepository.existsById(id)) {
            throw new RuntimeException("Restaurant not found");
        }
        restaurantRepository.deleteById(id);
    }
}
