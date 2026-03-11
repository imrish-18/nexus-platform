package com.nexus.user.service;


import com.nexus.user.domain.model.UserProfile;
import com.nexus.user.domain.port.in.CreateProfileUseCase;
import com.nexus.user.repository.UserProfileRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class CreateProfileService implements CreateProfileUseCase {

    private final UserProfileRepository repository;

    @Override
    public void create(String userId, String email) {

        UserProfile profile = new UserProfile(userId, email);

        repository.save(profile);

        log.info("user  is saved to database {} ",profile.getId());
    }
}
