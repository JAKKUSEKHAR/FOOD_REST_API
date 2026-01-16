package com.food.rest.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
//import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.food.rest.entity.Food;
import com.food.rest.exception.FoodNotFoundException;
import com.food.rest.service.FoodService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/food")
//@CrossOrigin(originPatterns = "http://localhost:5173")
public class FoodController {
  
	@Autowired
	 FoodService fservice;
	
	@PostMapping("/add")     // POST :  /api/food/add
	public ResponseEntity<String> addFood(@Valid @RequestBody Food food)
	{
		 
		return new ResponseEntity<>(fservice.saveFood(food),HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Food>> viewAllFood()
	{
		return new ResponseEntity<>(fservice.getAllFood(),HttpStatus.ACCEPTED);
	}
	
	@DeleteMapping("/delete/{id}")  //DELETE : /api/food/delete/{id}
	public ResponseEntity<Void> deleteFoodById(@PathVariable int id)
	{
		fservice.deleteFoodById(id);
		return ResponseEntity
				.status(204)
				.build();
	}
	
	@PutMapping("/update/{id}")
	public Food updateFood(@PathVariable int id , @RequestBody Food updatedFood)
	{
		return fservice.updateFoodById(id, updatedFood);
	}
	
	@PatchMapping("/update/{id}")
	public Food FoodPatch(@PathVariable int id , @RequestBody Food updatedFood)
	{
		return fservice.updatePartialFoodById(id, updatedFood);
	}
	
	@GetMapping("/{id}")
	public Food getFood(@PathVariable int id) throws FoodNotFoundException
	{
		Food food = fservice.getFoodById(id);
		
		if(food == null)
		{	
			throw new FoodNotFoundException("Food Not Found With Id : " + id);
		}
		return food;
	}
	
	
	//Local Exception Handler
//	@ExceptionHandler(FoodNotFoundException.class)
//	public ResponseEntity<String> handleException(Exception ex)
//	{
//		System.out.println(ex.getMessage());
//		return ResponseEntity
//				.status(HttpStatus.NOT_FOUND)
//				.body(ex.getMessage());
//	}
	
}
