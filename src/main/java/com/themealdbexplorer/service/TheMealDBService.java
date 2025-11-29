package com.themealdbexplorer.service;

import com.themealdbexplorer.config.TheMealDBConfig;
import com.themealdbexplorer.dto.CategoryDTO;
import com.themealdbexplorer.dto.CategoryResponse;
import com.themealdbexplorer.dto.MealDTO;
import com.themealdbexplorer.dto.MealResponse;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.jboss.logging.Logger;

import java.util.Collections;
import java.util.List;

@ApplicationScoped
public class TheMealDBService {
    
    private static final Logger LOG = Logger.getLogger(TheMealDBService.class);
    
    @Inject
    @RestClient
    TheMealDBClient mealDBClient;
    
    @Inject
    CacheService cacheService;
    
    @Inject
    TheMealDBConfig config;
    
    public List<MealDTO> searchMeals(String searchTerm) {
        if (searchTerm == null || searchTerm.trim().isEmpty()) {
            return Collections.emptyList();
        }
        
        String cacheKey = "search:" + searchTerm.toLowerCase();
        @SuppressWarnings("unchecked")
        List<MealDTO> cached = cacheService.get(cacheKey, List.class);
        if (cached != null) {
            LOG.debugf("Cache hit for search: %s", searchTerm);
            return cached;
        }
        
        try {
            MealResponse response = mealDBClient.searchMeals(searchTerm.trim());
            List<MealDTO> meals = response != null && response.getMeals() != null
                    ? response.getMeals()
                    : Collections.emptyList();
            cacheService.put(cacheKey, meals);
            return meals;
        } catch (Exception e) {
            LOG.errorf(e, "Error searching meals for term: %s", searchTerm);
            return Collections.emptyList();
        }
    }
    
    public MealDTO getMealById(String id) {
        if (id == null || id.trim().isEmpty()) {
            return null;
        }
        
        String cacheKey = "meal:" + id;
        MealDTO cached = cacheService.get(cacheKey, MealDTO.class);
        if (cached != null) {
            LOG.debugf("Cache hit for meal ID: %s", id);
            return cached;
        }
        
        try {
            MealResponse response = mealDBClient.getMealById(id.trim());
            if (response != null && response.getMeals() != null && !response.getMeals().isEmpty()) {
                MealDTO meal = response.getMeals().get(0);
                cacheService.put(cacheKey, meal);
                return meal;
            }
            return null;
        } catch (Exception e) {
            LOG.errorf(e, "Error fetching meal by ID: %s", id);
            return null;
        }
    }
    
    public List<MealDTO> getMealsByCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            return Collections.emptyList();
        }
        
        String cacheKey = "category:" + category.toLowerCase();
        @SuppressWarnings("unchecked")
        List<MealDTO> cached = cacheService.get(cacheKey, List.class);
        if (cached != null) {
            LOG.debugf("Cache hit for category: %s", category);
            return cached;
        }
        
        try {
            MealResponse response = mealDBClient.getMealsByCategory(category.trim());
            List<MealDTO> meals = response != null && response.getMeals() != null
                    ? response.getMeals()
                    : Collections.emptyList();
            cacheService.put(cacheKey, meals);
            return meals;
        } catch (Exception e) {
            LOG.errorf(e, "Error fetching meals by category: %s", category);
            return Collections.emptyList();
        }
    }
    
    public List<CategoryDTO> getCategories() {
        String cacheKey = "categories";
        @SuppressWarnings("unchecked")
        List<CategoryDTO> cached = cacheService.get(cacheKey, List.class);
        if (cached != null) {
            LOG.debug("Cache hit for categories");
            return cached;
        }
        
        try {
            CategoryResponse response = mealDBClient.getCategories();
            List<CategoryDTO> categories = response != null && response.getCategories() != null
                    ? response.getCategories()
                    : Collections.emptyList();
            cacheService.put(cacheKey, categories, 7200);
            return categories;
        } catch (Exception e) {
            LOG.errorf(e, "Error fetching categories");
            return Collections.emptyList();
        }
    }
    
    public MealDTO getRandomMeal() {
        try {
            MealResponse response = mealDBClient.getRandomMeal();
            if (response != null && response.getMeals() != null && !response.getMeals().isEmpty()) {
                MealDTO meal = response.getMeals().get(0);
                if (meal.getIdMeal() != null) {
                    cacheService.put("meal:" + meal.getIdMeal(), meal);
                }
                return meal;
            }
            return null;
        } catch (Exception e) {
            LOG.errorf(e, "Error fetching random meal");
            return null;
        }
    }
}

