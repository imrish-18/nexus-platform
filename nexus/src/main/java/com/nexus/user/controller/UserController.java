package com.nexus.user.controller;

import com.nexus.user.domain.model.UserProfile;
import com.nexus.user.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserProfileRepository repository;

    @GetMapping("/me")
    public UserProfile getProfile(
            @RequestHeader("X-User-Id") String userId) {

        return repository.findByUserId(userId);
    }
}
