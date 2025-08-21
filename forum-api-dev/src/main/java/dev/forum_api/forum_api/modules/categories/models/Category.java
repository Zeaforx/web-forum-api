package dev.forum_api.forum_api.modules.categories.models;

import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.*;

import lombok.*;

@Document(collection = "categories")
@Data
@NoArgsConstructor
public class Category {
    @Id
    private String id;
    private String name;
    private String description;
    private String iconUrl;
    private String slug; // A URL-friendly version of the name
}
