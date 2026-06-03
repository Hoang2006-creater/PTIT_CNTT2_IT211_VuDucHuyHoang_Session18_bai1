package com.re.session18_bai1.service.impl;

import com.re.session18_bai1.config.JwtService;
import com.re.session18_bai1.model.dto.request.LoginRequest;
import com.re.session18_bai1.model.dto.request.RegisterRequest;
import com.re.session18_bai1.model.dto.response.AuthResponse;
import com.re.session18_bai1.model.entity.User;
import com.re.session18_bai1.repository.UserRepository;
import com.re.session18_bai1.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl
        implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Override
    public void register(RegisterRequest request) {

        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("Email already exists");
        }

        User user = User.builder()
                .phone(request.getPhone())
                .email(request.getEmail())
                .password(
                        passwordEncoder.encode(
                                request.getPassword()))
                .role("ROLE_USER")
                .build();

        userRepository.save(user);
    }

    @Override
    public AuthResponse login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        String accessToken =
                jwtService.generateToken(request.getEmail());

        String refreshToken =
                jwtService.generateToken(request.getEmail());

        return new AuthResponse(
                accessToken,
                refreshToken
        );
    }
}