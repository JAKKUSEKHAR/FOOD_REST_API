package com.food.rest.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.food.rest.entity.Food;
import com.food.rest.repo.FoodRepo;

@Service
public class FoodServiceImpl implements FoodService{
 
	@Autowired
	FoodRepo frepo;

	@Override
	public String saveFood(Food food) {
		frepo.save(food);
		return "Saved Successfully";

	}

	@Override
	public List<Food> getAllFood() {
       return  frepo.findAll();
	
	}

	@Override
	public void deleteFoodById(int fid) {
		frepo.deleteById(fid);
	}

	@Override
	public Food updateFoodById(int fid, Food food) {
		Food existingFood= frepo.findById(fid).orElse(null);
		
		if(existingFood != null)
		{
			
		existingFood.setFoodName(food.getFoodName());
		existingFood.setCatagory(food.getCatagory());
		existingFood.setPrice(food.getPrice());
		return frepo.save(existingFood);
		}
		
	  return null;
	}

	@Override
	public Food updatePartialFoodById(int fid, Food food) {
Food existingFood= frepo.findById(fid).orElse(null);
		
		if(existingFood != null)
		{
			if(food.getFoodName()!=null)
		         existingFood.setFoodName(food.getFoodName());
	        if(food.getCatagory()!=null)
			    existingFood.setCatagory(food.getCatagory());
		    if(food.getPrice()!=0)
	            existingFood.setPrice(food.getPrice());
		    
		   return frepo.save(existingFood);
		}
		
	  return null;
	}

	@Override
	public Food getFoodById(int id) {
		
		return frepo.findById(id)
				.orElse(null);
	}
	


}
