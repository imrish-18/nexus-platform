package com.nexus.user.domain.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Document(collection = "user_profiles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserProfile {

    @Id
    private String id;

    private String userId;
    private String email;
    private String name;

    public UserProfile(String userId, String email) {
        this.userId = userId;
        this.email = email;
    }
}

