package com.nexus.user.domain.port.in;

import com.nexus.user.domain.model.UserProfile;

public interface GetProfileUseCase {

    UserProfile getByUserId(String userId);
}
