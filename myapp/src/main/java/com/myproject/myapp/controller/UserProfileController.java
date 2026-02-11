package com.myproject.myapp.controller;

import com.myproject.myapp.model.UserProfile;
import com.myproject.myapp.model.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/users")
public class UserProfileController {
    
    private List<UserProfile> users = new ArrayList<>(Arrays.asList(
        new UserProfile(1L, "john_doe", "john@example.com", "John Doe", 28, "USA", "Software engineer", true),
        new UserProfile(2L, "jane_smith", "jane@example.com", "Jane Smith", 32, "Canada", "Product manager", true),
        new UserProfile(3L, "bob_wilson", "bob@example.com", "Bob Wilson", 25, "USA", "Designer", false),
        new UserProfile(4L, "alice_johnson", "alice@example.com", "Alice Johnson", 30, "UK", "Data analyst", true)
    ));

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserProfile>>> getAllUsers() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Users retrieved successfully", users));
    }

    @GetMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> getUserById(@PathVariable Long userId) {
        Optional<UserProfile> user = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();
        if (user.isPresent()) {
            return ResponseEntity.ok(new ApiResponse<>(true, "User retrieved successfully", user.get()));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ApiResponse<>(false, "User not found", null));
    }

    @GetMapping("/search/username/{username}")
    public ResponseEntity<ApiResponse<UserProfile>> searchByUsername(@PathVariable String username) {
        Optional<UserProfile> user = users.stream()
            .filter(u -> u.getUsername().equalsIgnoreCase(username))
            .findFirst();
        if (user.isPresent()) {
            return ResponseEntity.ok(new ApiResponse<>(true, "User found", user.get()));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ApiResponse<>(false, "User not found", null));
    }

    @GetMapping("/country/{country}")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getUsersByCountry(@PathVariable String country) {
        List<UserProfile> results = users.stream()
            .filter(u -> u.getCountry().equalsIgnoreCase(country))
            .toList();
        return ResponseEntity.ok(new ApiResponse<>(true, "Users retrieved by country", results));
    }

    @GetMapping("/age-range")
    public ResponseEntity<ApiResponse<List<UserProfile>>> getUsersByAgeRange(
            @RequestParam Integer minAge,
            @RequestParam Integer maxAge) {
        List<UserProfile> results = users.stream()
            .filter(u -> u.getAge() >= minAge && u.getAge() <= maxAge)
            .toList();
        return ResponseEntity.ok(new ApiResponse<>(true, "Users retrieved by age range", results));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserProfile>> createUser(@RequestBody UserProfile userProfile) {
        if (users.isEmpty()) {
            userProfile.setUserId(1L);
        } else {
            Long maxId = users.stream().mapToLong(UserProfile::getUserId).max().orElse(0L);
            userProfile.setUserId(maxId + 1);
        }
        userProfile.setActive(true);
        users.add(userProfile);
        return ResponseEntity.status(HttpStatus.CREATED)
            .body(new ApiResponse<>(true, "User profile created successfully", userProfile));
    }

    @PutMapping("/{userId}")
    public ResponseEntity<ApiResponse<UserProfile>> updateUser(@PathVariable Long userId, @RequestBody UserProfile userDetails) {
        Optional<UserProfile> userOpt = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();
        if (userOpt.isPresent()) {
            UserProfile user = userOpt.get();
            user.setUsername(userDetails.getUsername());
            user.setEmail(userDetails.getEmail());
            user.setFullName(userDetails.getFullName());
            user.setAge(userDetails.getAge());
            user.setCountry(userDetails.getCountry());
            user.setBio(userDetails.getBio());
            return ResponseEntity.ok(new ApiResponse<>(true, "User profile updated successfully", user));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ApiResponse<>(false, "User not found", null));
    }

    @PatchMapping("/{userId}/activate")
    public ResponseEntity<ApiResponse<UserProfile>> activateUser(@PathVariable Long userId) {
        Optional<UserProfile> userOpt = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();
        if (userOpt.isPresent()) {
            UserProfile user = userOpt.get();
            user.setActive(true);
            return ResponseEntity.ok(new ApiResponse<>(true, "User activated successfully", user));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ApiResponse<>(false, "User not found", null));
    }

    @PatchMapping("/{userId}/deactivate")
    public ResponseEntity<ApiResponse<UserProfile>> deactivateUser(@PathVariable Long userId) {
        Optional<UserProfile> userOpt = users.stream().filter(u -> u.getUserId().equals(userId)).findFirst();
        if (userOpt.isPresent()) {
            UserProfile user = userOpt.get();
            user.setActive(false);
            return ResponseEntity.ok(new ApiResponse<>(true, "User deactivated successfully", user));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ApiResponse<>(false, "User not found", null));
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<ApiResponse<String>> deleteUser(@PathVariable Long userId) {
        boolean removed = users.removeIf(u -> u.getUserId().equals(userId));
        if (removed) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT)
                .body(new ApiResponse<>(true, "User deleted successfully", null));
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
            .body(new ApiResponse<>(false, "User not found", null));
    }
}
