package org.example.ite3rdecommerceapplication.features.auth;


import org.example.ite3rdecommerceapplication.features.auth.dto.RegisterRequest;
import org.example.ite3rdecommerceapplication.features.auth.dto.RegisterResponse;

public interface AuthService {
    RegisterResponse register(RegisterRequest registerRequest);
}