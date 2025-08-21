package dev.forum_api.forum_api.common;

import lombok.Data; // Assuming Lombok is available
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DataResponse<T> {
    private List<T> content; // This will hold your list of generic items (e.g., users)
    private Integer pageCount;
    private Integer pageId;
    private Integer limit;
    private Integer totalCount;

    // You can add a constructor that takes the list and calculates pageCount, etc.,
    // or set these values explicitly based on your pagination logic.
    public DataResponse(List<T> content, Integer pageId, Integer limit, Integer totalCount) {
        this.content = content;
        this.pageId = pageId;
        this.limit = limit;
        // Calculate pageCount - this is a simple example, adjust as needed
        this.totalCount = totalCount; 
        this.pageCount = (int) Math.ceil((double) totalCount / limit);
    }
}