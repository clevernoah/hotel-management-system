
package com.hotel.management.auth;

import com.hotel.management.auth.dto.LoginRequest;
import com.hotel.management.auth.dto.LoginResponse;
import com.hotel.management.security.JwtService;
import com.hotel.management.user.User;
import com.hotel.management.user.UserRepository;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthService(
            AuthenticationManager authenticationManager,
            UserRepository userRepository,
            JwtService jwtService) {

        this.authenticationManager = authenticationManager;
        this.userRepository = userRepository;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {

        // Verify the submitted username and password.
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getUsername(),
                request.getPassword()
            )
        );

        // Retrieve the authenticated user.
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() ->
                    new RuntimeException("User not found")
                );

        // Generate JWT.
        String token = jwtService.generateToken(user);

        return new LoginResponse(
            token,
            jwtService.getExpiration(),
            user.getUserId(),
            user.getUsername(),
            user.getRole().getRoleName()
        );
    }
}
