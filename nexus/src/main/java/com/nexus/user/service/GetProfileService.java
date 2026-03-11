package com.nexus.user.service;


import com.nexus.user.domain.model.UserProfile;
import com.nexus.user.domain.port.in.GetProfileUseCase;
import com.nexus.user.domain.port.out.UserProfileRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GetProfileService implements GetProfileUseCase {

    private final UserProfileRepositoryPort repository;

    @Override
    public UserProfile getByUserId(String userId) {

        return repository.findByUserId(userId);
    }
}
