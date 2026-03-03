package com.satyanand.authservice.security;

import com.satyanand.authservice.dto.AuthenticationRequest;
import com.satyanand.authservice.dto.AuthenticationResponse;
import com.satyanand.authservice.dto.RegisterRequest;
import com.satyanand.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;

    public AuthenticationResponse register(RegisterRequest request){
        return null;
    }

    public AuthenticationResponse login(AuthenticationRequest request){
        return null;
    }
}
