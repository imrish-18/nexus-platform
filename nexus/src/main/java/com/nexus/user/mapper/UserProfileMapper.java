package com.nexus.user.mapper;


import com.nexus.user.adapter.UserProfileDocument;
import com.nexus.user.domain.model.UserProfile;

public class UserProfileMapper {

    public static UserProfileDocument toDocument(UserProfile profile) {

        UserProfileDocument doc = new UserProfileDocument();

        doc.setUserId(profile.getUserId());
        doc.setEmail(profile.getEmail());

        return doc;
    }

    public static UserProfile toDomain(UserProfileDocument doc) {

        return new UserProfile(
                doc.getUserId(),
                doc.getEmail()
        );
    }
}
