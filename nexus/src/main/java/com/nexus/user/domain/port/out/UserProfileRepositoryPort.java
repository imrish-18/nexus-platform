package com.nexus.user.domain.port.out;

import com.nexus.user.domain.model.UserProfile;

public interface UserProfileRepositoryPort {

    void save(UserProfile profile);

    UserProfile findByUserId(String userId);
}
