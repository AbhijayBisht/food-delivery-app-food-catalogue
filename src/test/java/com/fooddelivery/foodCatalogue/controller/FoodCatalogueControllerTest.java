package com.fooddelivery.foodCatalogue.controller;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import com.fooddelivery.foodCatalogue.dto.FoodCataloguePage;
import com.fooddelivery.foodCatalogue.dto.FoodItemDTO;
import com.fooddelivery.foodCatalogue.service.FoodCatalogueService;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class FoodCatalogueControllerTest {

	@InjectMocks
	FoodCatalogueController foodCatalogueController;
	
	@Mock
	FoodCatalogueService foodCatalogueService;
	
	
	@BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }
	
    @Test
    void addFoodItem_ShouldReturnCreatedStatus() {
        
        FoodItemDTO foodItemDTO = new FoodItemDTO();
        when(foodCatalogueService.addFoodItem(any(FoodItemDTO.class))).thenReturn(foodItemDTO);

        ResponseEntity<FoodItemDTO> response = foodCatalogueController.addFoodItem(foodItemDTO);
        
        verify(foodCatalogueService, times(1)).addFoodItem(foodItemDTO);
        assert response.getStatusCode() == HttpStatus.CREATED;
        assert response.getBody() == foodItemDTO;
    }
	
    
    @Test
    void fetchRestauDetailsWithFoodMenu_ShouldReturnOkStatus() {
        
        int restaurantId = 123;
        FoodCataloguePage foodCataloguePage = new FoodCataloguePage();
        when(foodCatalogueService.fetchFoodCataloguePageDetails(restaurantId)).thenReturn(foodCataloguePage);

        ResponseEntity<FoodCataloguePage> response = foodCatalogueController.fetchRestauDetailsWithFoodMenu(restaurantId);

        verify(foodCatalogueService, times(1)).fetchFoodCataloguePageDetails(restaurantId);
        assert response.getStatusCode() == HttpStatus.OK;
        assert response.getBody() == foodCataloguePage;
    }
}
