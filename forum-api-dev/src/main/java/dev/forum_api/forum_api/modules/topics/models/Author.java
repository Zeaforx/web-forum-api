package dev.forum_api.forum_api.modules.topics.models;

import lombok.*;

@Data
public class Author {
    private String username;
    private String userId;
    public Author(String username, String userId) {
        this.userId = userId;
        this.username = username;
    }
}
