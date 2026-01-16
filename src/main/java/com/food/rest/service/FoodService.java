package com.food.rest.service;

import java.util.List;

import com.food.rest.entity.Food;

public interface FoodService {

	String saveFood(Food food);
	
	List<Food> getAllFood();
 
	void deleteFoodById(int fid);
	
	Food updateFoodById(int fid , Food food);
	
	Food updatePartialFoodById(int fid , Food food);
	
	Food getFoodById(int id);
	
}
