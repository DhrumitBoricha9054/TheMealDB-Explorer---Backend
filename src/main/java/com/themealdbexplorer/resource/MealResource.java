package com.themealdbexplorer.resource;

import com.themealdbexplorer.dto.MealDTO;
import com.themealdbexplorer.service.TheMealDBService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/api/meals")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class MealResource {
    
    private static final Logger LOG = Logger.getLogger(MealResource.class);
    
    @Inject
    TheMealDBService mealDBService;
    
    @GET
    @Path("/search")
    public Response searchMeals(@QueryParam("q") String query) {
        if (query == null || query.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "Query parameter 'q' is required"))
                    .build();
        }
        
        try {
            List<MealDTO> meals = mealDBService.searchMeals(query);
            Map<String, Object> response = new HashMap<>();
            response.put("meals", meals);
            response.put("count", meals.size());
            return Response.ok(response).build();
        } catch (Exception e) {
            LOG.errorf(e, "Error searching meals");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(Map.of("error", "Failed to search meals"))
                    .build();
        }
    }
    
    @GET
    @Path("/{id}")
    public Response getMealById(@PathParam("id") String id) {
        if (id == null || id.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "Meal ID is required"))
                    .build();
        }
        
        try {
            MealDTO meal = mealDBService.getMealById(id);
            if (meal == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(Map.of("error", "Meal not found"))
                        .build();
            }
            
            Map<String, Object> mealResponse = buildMealResponse(meal);
            return Response.ok(mealResponse).build();
        } catch (Exception e) {
            LOG.errorf(e, "Error fetching meal by ID: %s", id);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(Map.of("error", "Failed to fetch meal"))
                    .build();
        }
    }
    
    @GET
    @Path("/random")
    public Response getRandomMeal() {
        try {
            MealDTO meal = mealDBService.getRandomMeal();
            if (meal == null) {
                return Response.status(Response.Status.NOT_FOUND)
                        .entity(Map.of("error", "No random meal available"))
                        .build();
            }
            
            Map<String, Object> mealResponse = buildMealResponse(meal);
            return Response.ok(mealResponse).build();
        } catch (Exception e) {
            LOG.errorf(e, "Error fetching random meal");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(Map.of("error", "Failed to fetch random meal"))
                    .build();
        }
    }
    
    @GET
    @Path("/category/{category}")
    public Response getMealsByCategory(@PathParam("category") String category) {
        if (category == null || category.trim().isEmpty()) {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(Map.of("error", "Category is required"))
                    .build();
        }
        
        try {
            List<MealDTO> meals = mealDBService.getMealsByCategory(category);
            Map<String, Object> response = new HashMap<>();
            response.put("meals", meals);
            response.put("count", meals.size());
            response.put("category", category);
            return Response.ok(response).build();
        } catch (Exception e) {
            LOG.errorf(e, "Error fetching meals by category: %s", category);
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(Map.of("error", "Failed to fetch meals by category"))
                    .build();
        }
    }
    
    private Map<String, Object> buildMealResponse(MealDTO meal) {
        Map<String, Object> response = new HashMap<>();
        response.put("id", meal.getIdMeal());
        response.put("name", meal.getStrMeal());
        response.put("category", meal.getStrCategory());
        response.put("area", meal.getStrArea());
        response.put("instructions", meal.getStrInstructions());
        response.put("thumbnail", meal.getStrMealThumb());
        response.put("youtube", meal.getStrYoutube());
        response.put("tags", meal.getStrTags());
        response.put("source", meal.getStrSource());
        response.put("ingredients", meal.getIngredients());
        return response;
    }
}

