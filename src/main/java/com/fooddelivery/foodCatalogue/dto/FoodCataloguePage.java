package com.fooddelivery.foodCatalogue.dto;

import java.util.List;

import com.fooddelivery.foodCatalogue.entity.FoodItem;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodCataloguePage {

	private Restaurant restaurant;
	private List<FoodItem> foodItemsList;
    
}
