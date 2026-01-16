package com.food.rest.entity;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
//import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Entity
public class Food {
   
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)
  private int foodId;
//  @NotNull(message="Food Name Must Not Be Null")
    @NotEmpty(message="Food Name must Not be Empty/Null, but allows White Spaces")
    @NotBlank(message="Food Name must Not be Empty/Null/White Space")
    @Size(min = 3 , message="Food name length should not be less than 3 characters")
    private String foodName;
  private String catagory;
  private double price;
  @Min(value = 1 , message="Quantity Must be Atleast One")
  @Max(value = 10 , message="Quantity Must be Maximum of 10")
  private int quantity;
//   @Pattern for Regular Expression
   @Email(message="Email Should be Like @gmail.com")
   private String email;
   @Pattern(regexp = "^[0-9]{10}" , message="Phone Number Must be 10 numbers and Should not Have Characters") 
   String phone;

	
}
