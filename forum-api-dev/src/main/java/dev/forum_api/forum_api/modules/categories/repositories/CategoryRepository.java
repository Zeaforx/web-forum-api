package dev.forum_api.forum_api.modules.categories.repositories;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import dev.forum_api.forum_api.modules.categories.models.Category;

import java.util.List;


public interface CategoryRepository extends MongoRepository<Category, String> {
    Optional<Category> findBySlug(String slug);
    // List<Category> find;

}
