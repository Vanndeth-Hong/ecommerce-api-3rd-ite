package org.example.ite3rdecommerceapplication.features.auth;

import jakarta.ws.rs.core.Response;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.ite3rdecommerceapplication.features.auth.dto.RegisterRequest;
import org.example.ite3rdecommerceapplication.features.auth.dto.RegisterResponse;
import org.example.ite3rdecommerceapplication.features.auth.dto.UserRole;
import org.example.ite3rdecommerceapplication.features.userprofile.UserProfile;
import org.example.ite3rdecommerceapplication.features.userprofile.UserProfileRepository;
import org.example.ite3rdecommerceapplication.security.KeycloakAdminClientProps;
import org.keycloak.admin.client.Keycloak;
import org.keycloak.admin.client.resource.RolesResource;
import org.keycloak.admin.client.resource.UserResource;
import org.keycloak.admin.client.resource.UsersResource;
import org.keycloak.representations.idm.CredentialRepresentation;
import org.keycloak.representations.idm.RoleRepresentation;
import org.keycloak.representations.idm.UserRepresentation;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final UserProfileRepository userProfileRepository;
    private final Keycloak keycloak;
    private final KeycloakAdminClientProps props;
    private final AuthMapper authMapper;

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) {

        // Validate password matching
        if (!registerRequest.password().equals(registerRequest.confirmedPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Passwords don't match!"
            );
        }

        // Create Keycloak user
        UsersResource usersResource = keycloak
                .realm(props.getTargetRealm())
                .users();

        UserRepresentation userRepresentation = new UserRepresentation();
        userRepresentation.setUsername(registerRequest.username());
        userRepresentation.setEmail(registerRequest.email());
        userRepresentation.setFirstName(registerRequest.firstName());
        userRepresentation.setLastName(registerRequest.lastName());
        userRepresentation.setEnabled(true);
        userRepresentation.setEmailVerified(false);

        // Set Keycloak custom attributes
        Map<String, List<String>> attributes = new HashMap<>();
        attributes.put("phoneNumber", List.of(registerRequest.phoneNumber()));
        userRepresentation.setAttributes(attributes);

        // Set Credential
        CredentialRepresentation credential = new CredentialRepresentation();
        credential.setType(CredentialRepresentation.PASSWORD);
        credential.setValue(registerRequest.password());
        userRepresentation.setEmailVerified(false);
        userRepresentation.setEnabled(true);
        userRepresentation.setCredentials(List.of(credential));


        try (Response response = usersResource.create(userRepresentation)) {
            log.info("Response status code: {}", response.getStatus());
            if (response.getStatus() == HttpStatus.CREATED.value()) {
                // Succeed situation
                UserRepresentation createdUser = keycloak.realm(props.getTargetRealm())
                        .users()
                        .search(userRepresentation.getUsername())
                        .getFirst();
                log.info("Created user: {}", createdUser.getId());

                UserResource userResource = keycloak.realm(props.getTargetRealm()).users().get(createdUser.getId());
                userResource.sendVerifyEmail();
                RolesResource roleResource = keycloak.realm(props.getTargetRealm()).roles();
                RoleRepresentation userRole = roleResource.get(UserRole.USER.name()).toRepresentation();
                RoleRepresentation studentRole = roleResource.get(UserRole.STUDENT.name()).toRepresentation();
                log.info("User's role: {}", userRole);
                log.info("Student's role: {}", studentRole);

                // Save user profile
                UserProfile userProfile = new UserProfile();
                userProfile.setUserId(createdUser.getId());
                userProfileRepository.save(userProfile);
                userResource.roles().realmLevel().add(List.of(userRole,studentRole));

                return authMapper.mapUserRepresentaionToRegisterResponse(createdUser);
            } else if (response.getStatus() == HttpStatus.CONFLICT.value()) {
                log.info("Check username or email already exists!");
            }
        }

        return null;
    }
}