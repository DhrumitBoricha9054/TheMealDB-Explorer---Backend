package com.themealdbexplorer.resource;

import com.themealdbexplorer.dto.CategoryDTO;
import com.themealdbexplorer.service.TheMealDBService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import org.jboss.logging.Logger;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Path("/api/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryResource {
    
    private static final Logger LOG = Logger.getLogger(CategoryResource.class);
    
    @Inject
    TheMealDBService mealDBService;
    
    @GET
    public Response getCategories() {
        try {
            List<CategoryDTO> categories = mealDBService.getCategories();
            Map<String, Object> response = new HashMap<>();
            response.put("categories", categories);
            response.put("count", categories.size());
            return Response.ok(response).build();
        } catch (Exception e) {
            LOG.errorf(e, "Error fetching categories");
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(Map.of("error", "Failed to fetch categories"))
                    .build();
        }
    }
}

