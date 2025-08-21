package dev.forum_api.forum_api.modules.user.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;

import dev.forum_api.forum_api.modules.user.models.User;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);

    Boolean existsByUsername(String username);

    Boolean existsByEmail(String email);

    // String getCurrentUserId(Authentication authentication) {
    // if (authentication != null && authentication.isAuthenticated()) {
    // Object principal = authentication.getPrincipal();
    // if (principal instanceof UserDetails) {
    // // Assuming UserDetailsImpl has a getId() method
    // return ((UserDetailsImpl) principal).getId();
    // }
    // // Fallback if principal is just the username string
    // return principal.toString();
    // }
    // return null; // Or throw an exception if user is not authenticated
    // }

}
