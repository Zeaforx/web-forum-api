package dev.forum_api.forum_api.modules.user.controllers;

import java.util.Optional;

import org.springframework.web.bind.annotation.*;

import dev.forum_api.forum_api.common.Response;
import dev.forum_api.forum_api.modules.user.models.User;
import dev.forum_api.forum_api.modules.user.payload.request.UpdateUserDTO;
import dev.forum_api.forum_api.modules.user.payload.response.UpdateUserResponse;
import dev.forum_api.forum_api.modules.user.repository.UserRepository;
import dev.forum_api.forum_api.security.utils.AuthUtils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/user")
public class UserControllers {
    public static final Logger log = LoggerFactory.getLogger(UserControllers.class);
    private final UserRepository userRepository;

    public UserControllers(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    // @ResponseStatus(H)
    @GetMapping("/profile")
    public Response<User> getCurrentUser() {
        String currentUserId = AuthUtils.getCurrentUserId();
        if (currentUserId == null) {
            return new Response<>(false, "User not authenticated", null);
        }

        log.info("Fetching current user with ID: {}", currentUserId);
        Optional<User> userOpt = userRepository.findById(currentUserId);

        if (userOpt.isEmpty()) {
            return new Response<>(false, "User not found", null);
        }

        return new Response<>(true, "Profile successfully fetched", userOpt.get());
    }

    @PutMapping("/profile")
    @ResponseStatus(HttpStatus.OK)
    ResponseEntity<UpdateUserResponse> updateUserProfile(@RequestBody UpdateUserDTO updateDTO) {
        String currentUserId = AuthUtils.getCurrentUserId();
        if (currentUserId == null) {
            log.warn("Attempted to update profile for a user that is not authenticated.");
            return ResponseEntity
                    .status(HttpStatus.UNAUTHORIZED)
                    .body(new UpdateUserResponse(false, "User not authenticated"));

        }
        Optional<User> optionalUser = userRepository.findById(currentUserId);
        if (!optionalUser.isPresent()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(new UpdateUserResponse(false, "User not found"));
        }
        User currentUser = optionalUser.get();
        // log.info("Updating profile for user ID: {}", currentUserId);
        // log.info("Current user details: {}", currentUser);
        // log.info("Update details: {}", updateDTO);
        if (updateDTO.getUsername() != null && !updateDTO.getUsername().isEmpty()) {
            currentUser.setUsername(updateDTO.getUsername());
        }

        if (updateDTO.getBio() != null && !updateDTO.getBio().isEmpty()) {
            currentUser.setBio(updateDTO.getBio());
        }

        if (updateDTO.getAvatarUrl() != null && !updateDTO.getAvatarUrl().isEmpty()) {
            currentUser.setAvatarUrl(updateDTO.getAvatarUrl());
        }

        if (updateDTO.getLocation() != null && !updateDTO.getLocation().isEmpty()) {
            currentUser.setLocation(updateDTO.getLocation());
        }

        log.info(currentUserId + " updated profile: " + currentUser);
        userRepository.save(currentUser);
        return ResponseEntity.ok(
                new UpdateUserResponse(true, "Profile updated successfully"));
    }
}
