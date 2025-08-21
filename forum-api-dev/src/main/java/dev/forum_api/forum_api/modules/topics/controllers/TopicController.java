package dev.forum_api.forum_api.modules.topics.controllers;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.mongodb.core.aggregation.SelectionOperators.Top;
import org.springframework.security.config.annotation.web.headers.HeadersSecurityMarker;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import dev.forum_api.forum_api.common.Response;
import dev.forum_api.forum_api.modules.categories.models.Category;
import dev.forum_api.forum_api.modules.categories.repositories.CategoryRepository;
import dev.forum_api.forum_api.modules.topics.models.Author;
import dev.forum_api.forum_api.modules.topics.models.CategoryInfo;
import dev.forum_api.forum_api.modules.topics.models.Topic;
import dev.forum_api.forum_api.modules.topics.repositories.TopicRepository;
import dev.forum_api.forum_api.modules.user.models.User;
import dev.forum_api.forum_api.modules.user.repository.UserRepository;
import dev.forum_api.forum_api.security.jwt.JwtUtils;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api")
public class TopicController {

    private final JwtUtils jwtUtils;
    public static final Logger log = LoggerFactory.getLogger(TopicController.class);
    public final TopicRepository topicRepository;
    public final UserRepository userRepository;
    public final CategoryRepository categoryRepository;

    public TopicController(TopicRepository topicRepository, CategoryRepository categoryRepository, UserRepository userRepository, JwtUtils jwtUtils) {
        this.topicRepository = topicRepository;
        this.categoryRepository = categoryRepository;
        this.userRepository = userRepository;
        this.jwtUtils = jwtUtils;
    }



    @GetMapping("/{categorySlug}")
    public Response<Page<Topic>> getTopicsByCategorySlug(
            @PathVariable String categorySlug,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching topics for category ID: {} with page {} and size {}", categorySlug, page, size);
        Pageable pageable = PageRequest.of(page, size);
        Page<Topic> topics = topicRepository.findByCategoryCategoryName(categorySlug, pageable);

        // if (topics.isEmpty()) {
        // return new Response<>(false, "No topics found for the given category ID",
        // null);
        // }

        return new Response<>(true, "Topics successfully fetched", topics);
    }

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/{categorySlug}")
    public Response<Void> createATopic(
            @PathVariable String categorySlug,
            @RequestBody Topic topic
            ) {
                String userId = topic.getAuthor().getUserId();
                User AuthorUser = userRepository.findById(userId).orElse(null);
                Author author = new Author(AuthorUser.getId(), AuthorUser.getUsername());
                

                Category category = categoryRepository.findBySlug(categorySlug).orElse(null);
                CategoryInfo currentCategory = new CategoryInfo(category.getId(), category.getName(), category.getSlug());
                
                topic.setCategory(currentCategory);
                topic.setAuthor(author);
        
                topicRepository.save(topic);

        return new Response<>(true, "Topics created successfully", null);
    }
}

