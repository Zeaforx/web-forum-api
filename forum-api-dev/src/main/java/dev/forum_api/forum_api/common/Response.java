package dev.forum_api.forum_api.common;

// import lombok.*;

// @Data
public class Response<T> {
    public Boolean success;
    public String message;
    public T data;

    public Response(Boolean success, String message, T data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }
}
