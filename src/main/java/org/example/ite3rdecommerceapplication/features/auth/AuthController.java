package org.example.ite3rdecommerceapplication.features.auth;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.ite3rdecommerceapplication.features.auth.dto.RegisterRequest;
import org.example.ite3rdecommerceapplication.features.auth.dto.RegisterResponse;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping("/register")
    public RegisterResponse register(@Valid @RequestBody RegisterRequest registerRequest) {
        return authService.register(registerRequest);
    }

}