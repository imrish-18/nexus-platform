package com.nexus.user.adapter;


import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document("user_profiles")
public class UserProfileDocument {

    @Id
    private String id;

    private String userId;
    private String email;
}
