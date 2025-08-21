package dev.forum_api.forum_api.modules.user.payload.response;

import lombok.Data;

@Data
public class UpdateUserResponse {
    public Boolean success;
    public String message;

    public UpdateUserResponse(Boolean success, String message) {
        this.success = success;
        this.message = message;
    }
}
