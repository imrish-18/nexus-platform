package com.nexus.user.repository;



import com.nexus.user.adapter.UserProfileDocument;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpringDataUserProfileRepository
        extends MongoRepository<UserProfileDocument, String> {

    UserProfileDocument findByUserId(String userId);
}
