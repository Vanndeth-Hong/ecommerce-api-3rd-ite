package org.example.ite3rdecommerceapplication.features.userprofile;

import groovy.util.logging.Slf4j;
import lombok.RequiredArgsConstructor;
import org.example.ite3rdecommerceapplication.features.userprofile.dto.UserProfileResponse;
import org.example.ite3rdecommerceapplication.security.KeycloakAdminClientProps;

import org.example.ite3rdecommerceapplication.security.SecurityUtils;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserProfileServiceImpl implements UserProfileService{

    private final UserProfileMapper userProfileMapper;
    private final KeycloakAdminClientProps props;
    private final Keycloak keycloak;

    @Override
    public UserProfileResponse me() {
        // 1. Profile from Keycloak by userId
        String userId = SecurityUtils.extractUserId();
        UserRepresentation keycloakUser = keycloak.realm(props.getTargetRealm())
                .users()
                .get(userId)
                .toRepresentation();

        // 2. Profile from Database by userId
        return userProfileMapper.mapUserRepresentationToUserProfileResponse(keycloakUser);
    }


}
