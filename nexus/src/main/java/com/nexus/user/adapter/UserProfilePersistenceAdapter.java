package com.nexus.user.adapter;
import com.nexus.user.domain.model.UserProfile;
import com.nexus.user.domain.port.out.UserProfileRepositoryPort;
import com.nexus.user.mapper.UserProfileMapper;
import com.nexus.user.repository.SpringDataUserProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class UserProfilePersistenceAdapter
        implements UserProfileRepositoryPort {

    private final SpringDataUserProfileRepository repository;

    @Override
    public void save(UserProfile profile) {

        repository.save(
                UserProfileMapper.toDocument(profile)
        );
    }

    @Override
    public UserProfile findByUserId(String userId) {

        UserProfileDocument doc =
                repository.findByUserId(userId);

        return UserProfileMapper.toDomain(doc);
    }
}
