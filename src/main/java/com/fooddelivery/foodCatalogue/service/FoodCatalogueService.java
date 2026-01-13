package com.fooddelivery.foodCatalogue.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fooddelivery.foodCatalogue.dto.FoodCataloguePage;
import com.fooddelivery.foodCatalogue.dto.FoodItemDTO;
import com.fooddelivery.foodCatalogue.dto.Restaurant;
import com.fooddelivery.foodCatalogue.entity.FoodItem;
import com.fooddelivery.foodCatalogue.mapper.FoodItemMapper;
import com.fooddelivery.foodCatalogue.repo.FoodItemRepo;

@Service
public class FoodCatalogueService {

	@Autowired
    FoodItemRepo foodItemRepo;

    @Autowired
    RestTemplate restTemplate;


    public FoodItemDTO addFoodItem(FoodItemDTO foodItemDTO) {
        FoodItem foodItemSavedInDB = foodItemRepo.save(FoodItemMapper.INSTANCE.mapFoodItemDTOToFoodItem(foodItemDTO));
        return FoodItemMapper.INSTANCE.mapFoodItemToFoodItemDto(foodItemSavedInDB);
    }

    
////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

    
    // fetching restaurant details via restaurant ID
    private Restaurant fetchRestaurantDetailsFromRestaurantMS(Integer restaurantId) {
    	return restTemplate.getForObject("http://RESTAURANT-SERVICE/restaurant/fetchById/"+restaurantId, Restaurant.class);
    }
    
    // fetching food item list from restaurant
    private List<FoodItem> fetchFoodItemList(Integer restaurantId) {
    	return foodItemRepo.findByRestaurantId(restaurantId);
    }


    // creating food catalog page based on restaurant and food item provided
    private FoodCataloguePage createFoodCataloguePage(List<FoodItem> foodItemList, Restaurant restaurant) {
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        foodCataloguePage.setFoodItemsList(foodItemList);
        foodCataloguePage.setRestaurant(restaurant);
        return foodCataloguePage;
    }

    
    // returning the food catalog page with all details
    public FoodCataloguePage fetchFoodCataloguePageDetails(Integer restaurantId) {
        List<FoodItem> foodItemList =  fetchFoodItemList(restaurantId);
        Restaurant restaurant = fetchRestaurantDetailsFromRestaurantMS(restaurantId);
        return createFoodCataloguePage(foodItemList, restaurant);
    }

}
