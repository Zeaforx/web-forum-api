package dev.forum_api.forum_api.modules.topics.models;

import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.annotation.*;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Document(collection = "topics")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Topic {
    @Id
    private String id;
    @NotNull
    private String title;
    @NotNull
    private String content;
    @NotNull
    private Author author;
    private CategoryInfo category;

}
