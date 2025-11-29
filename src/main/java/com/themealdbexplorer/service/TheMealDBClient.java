package com.themealdbexplorer.service;

import com.themealdbexplorer.dto.CategoryResponse;
import com.themealdbexplorer.dto.MealResponse;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.annotation.RegisterClientHeaders;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "themealdb-api")
@RegisterClientHeaders
public interface TheMealDBClient {
    
    @GET
    @Path("/search.php")
    @Produces(MediaType.APPLICATION_JSON)
    MealResponse searchMeals(@QueryParam("s") String searchTerm);
    
    @GET
    @Path("/lookup.php")
    @Produces(MediaType.APPLICATION_JSON)
    MealResponse getMealById(@QueryParam("i") String id);
    
    @GET
    @Path("/filter.php")
    @Produces(MediaType.APPLICATION_JSON)
    MealResponse getMealsByCategory(@QueryParam("c") String category);
    
    @GET
    @Path("/categories.php")
    @Produces(MediaType.APPLICATION_JSON)
    CategoryResponse getCategories();
    
    @GET
    @Path("/random.php")
    @Produces(MediaType.APPLICATION_JSON)
    MealResponse getRandomMeal();
}

