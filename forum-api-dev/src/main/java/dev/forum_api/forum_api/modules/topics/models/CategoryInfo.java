package dev.forum_api.forum_api.modules.topics.models;

import lombok.Data;

@Data
public class CategoryInfo {

    public String categoryId;

    public String categoryName;
    public String categorySlug;
    public CategoryInfo(String categoryId, String categoryName, String categorySlug) {
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.categorySlug = categorySlug;
    }
}
