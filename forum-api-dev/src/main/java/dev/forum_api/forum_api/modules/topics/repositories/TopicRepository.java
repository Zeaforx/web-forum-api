package dev.forum_api.forum_api.modules.topics.repositories;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;

import dev.forum_api.forum_api.modules.topics.models.Topic;

import java.util.List;

public interface TopicRepository extends MongoRepository<Topic, String> {

    Page<Topic> findByCategoryCategoryName(String categoryName, Pageable pageable);

    Page<Topic> findByCategoryCategorySlug(String categorySlug, Pageable pageable);

}
