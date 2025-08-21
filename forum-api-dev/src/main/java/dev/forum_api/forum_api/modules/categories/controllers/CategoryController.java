package dev.forum_api.forum_api.modules.categories.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.forum_api.forum_api.common.Response;
import dev.forum_api.forum_api.modules.categories.models.Category;
import dev.forum_api.forum_api.modules.categories.repositories.CategoryRepository;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    public static final Logger log = LoggerFactory.getLogger(CategoryController.class);
    public CategoryRepository categoryRepository;

    public CategoryController(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @GetMapping("/{id}")
    public Response<List<Category>> getCategory(@PathVariable Long id) {
        log.info("Fetching all categories");
        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty()) {
            log.warn("No categories found");
            return new Response<>(false, "No categories found", null);
        }
        log.info("Successfully fetched {} categories", categories.size());
        log.info("Successfully fetched {} categories", categories);
        return new Response<List<Category>>(true, "Categories fetched successfully", categories);
        // You can implement the logic to fetch and return categories here
        // For example, return categoryRepository.findAll();
    }
    
    @GetMapping("")
    public Response<List<Category>> getAllCategories() {
        log.info("Fetching all categories");
        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty()) {
            log.warn("No categories found");
            return new Response<>(false, "No categories found", null);
        }
        log.info("Successfully fetched {} categories", categories.size());
        log.info("Successfully fetched {} categories", categories);
        return new Response<List<Category>>(true, "Categories fetched successfully", categories);
        // You can implement the logic to fetch and return categories here
        // For example, return categoryRepository.findAll();
    }
}
