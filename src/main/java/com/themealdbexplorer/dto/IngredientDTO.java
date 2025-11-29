package com.themealdbexplorer.dto;

import java.util.ArrayList;
import java.util.List;

public class IngredientDTO {
    private String ingredient;
    private String measure;

    public IngredientDTO(String ingredient, String measure) {
        this.ingredient = ingredient;
        this.measure = measure;
    }

    public String getIngredient() {
        return ingredient;
    }

    public void setIngredient(String ingredient) {
        this.ingredient = ingredient;
    }

    public String getMeasure() {
        return measure;
    }

    public void setMeasure(String measure) {
        this.measure = measure;
    }

    public static List<IngredientDTO> extractIngredients(MealDTO meal) {
        List<IngredientDTO> ingredients = new ArrayList<>();
        
        String[] ingredientFields = {
            meal.getStrIngredient1(), meal.getStrIngredient2(), meal.getStrIngredient3(),
            meal.getStrIngredient4(), meal.getStrIngredient5(), meal.getStrIngredient6(),
            meal.getStrIngredient7(), meal.getStrIngredient8(), meal.getStrIngredient9(),
            meal.getStrIngredient10(), meal.getStrIngredient11(), meal.getStrIngredient12(),
            meal.getStrIngredient13(), meal.getStrIngredient14(), meal.getStrIngredient15(),
            meal.getStrIngredient16(), meal.getStrIngredient17(), meal.getStrIngredient18(),
            meal.getStrIngredient19(), meal.getStrIngredient20()
        };
        
        String[] measureFields = {
            meal.getStrMeasure1(), meal.getStrMeasure2(), meal.getStrMeasure3(),
            meal.getStrMeasure4(), meal.getStrMeasure5(), meal.getStrMeasure6(),
            meal.getStrMeasure7(), meal.getStrMeasure8(), meal.getStrMeasure9(),
            meal.getStrMeasure10(), meal.getStrMeasure11(), meal.getStrMeasure12(),
            meal.getStrMeasure13(), meal.getStrMeasure14(), meal.getStrMeasure15(),
            meal.getStrMeasure16(), meal.getStrMeasure17(), meal.getStrMeasure18(),
            meal.getStrMeasure19(), meal.getStrMeasure20()
        };
        
        for (int i = 0; i < ingredientFields.length; i++) {
            if (ingredientFields[i] != null && !ingredientFields[i].trim().isEmpty()) {
                String measure = (measureFields[i] != null && !measureFields[i].trim().isEmpty()) 
                    ? measureFields[i].trim() 
                    : "";
                ingredients.add(new IngredientDTO(ingredientFields[i].trim(), measure));
            }
        }
        
        return ingredients;
    }
}

