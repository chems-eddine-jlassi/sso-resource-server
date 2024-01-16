package com.makerlink.service;

import com.makerlink.configuration.JwtService;
import com.makerlink.entities.*;
import com.makerlink.iservice.IntAuthenticationService;
import com.makerlink.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService implements IntAuthenticationService {
    private  final UserRepository userRepository;
    private  final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private  final AuthenticationManager authenticationManager;


    @Override
    public AuthenticationResponse register(RegisterRequest request) {
        var user = User.builder().firstName(request.getFirstName()).
                lastName(request.getLastName()).email(request.getEmail()).address(request.getAddress()).
                phoneNumber(request.getPhoneNumber()).codepostal(request.getCodepostal()).
                password(passwordEncoder.encode(request.getPassword())).role(Role.ROLE_CLIENT).build();

        userRepository.save(user);
        var jwtToken = jwtService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    @Override
    public AuthenticationResponse authenticate(AuthenticationRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        var user = userRepository.findUsersByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("USer Not Found"));
        var jwtToken = jwtService.generateToken(user);

        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }
}



