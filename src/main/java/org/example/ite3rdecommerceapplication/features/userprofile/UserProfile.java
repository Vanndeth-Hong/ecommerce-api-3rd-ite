package org.example.ite3rdecommerceapplication.features.userprofile;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "user_profiles")
public class UserProfile {
    @Id
    private String userId; // From Keycloak
    private String gender;
    private String biography;
    private String address;
    private String profilePicture;
}
