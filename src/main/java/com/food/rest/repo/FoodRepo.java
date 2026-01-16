package com.food.rest.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.food.rest.entity.Food;

public interface FoodRepo extends JpaRepository<Food, Integer>{

	
}
