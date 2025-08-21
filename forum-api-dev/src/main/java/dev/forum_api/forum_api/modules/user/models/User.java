package dev.forum_api.forum_api.modules.user.models;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

@Document(collection = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    private String id;
    @NotBlank
    @Size(min = 3, max = 20)
    private String username;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Size(min = 6, max = 40)
    private String password;

    private String bio;
    private String avatarUrl; // URL to an image service or stored path
    private String location;

    private Instant registrationDate; // Automatically set on creation
    private Instant lastLogin;
    private Instant lastActivity;
    // private String device;

    private int postCount = 0; // Initialize to 0
    private int topicCount = 0; // Initialize to 0

    private boolean isEnabled = true; // For account activation/deactivation
    private boolean isLocked = false; // For temporary lockouts
    private Instant banUntil; // When a ban expires
    private String banReason;

    @DBRef
    private Set<Role> roles = new HashSet<>();

    public User(String username, String email, String password) {
        this.username = username;
        this.email = email;
        this.password = password;
        this.registrationDate = Instant.now(); // Set registration date to now
        this.lastLogin = Instant.now(); // Set last login to now
        this.lastActivity = Instant.now(); // Set last activity to now
        this.roles = new HashSet<>(); // Initialize roles to an empty set
        this.bio = "";
        this.avatarUrl = "";
        this.location = "";
    }
}
