package com.nexus.user.domain.port.in;

public interface CreateProfileUseCase {

    void create(String userId, String email);
}
