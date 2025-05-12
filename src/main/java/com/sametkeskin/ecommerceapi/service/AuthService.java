package com.sametkeskin.ecommerceapi.service;

import com.sametkeskin.ecommerceapi.dto.AuthResponse;
import com.sametkeskin.ecommerceapi.exception.AlreadyExistsException;
import com.sametkeskin.ecommerceapi.exception.NotFoundException;
import com.sametkeskin.ecommerceapi.model.User;
import com.sametkeskin.ecommerceapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {
    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;

    @Transactional(propagation = Propagation.REQUIRED)
    public AuthResponse createUser(String userName, String userSurname, String userEmail, String userPassword) {
        if (userRepository.existsByUserEmail((userEmail))) {
            throw new AlreadyExistsException("User already exists");
        }
        User user = new User();
        user.setUserName(userName);
        user.setUserSurname(userSurname);
        user.setUserEmail(userEmail);
        user.setUserPassword(passwordEncoder.encode(userPassword));
        userRepository.save(user);
        String jwtToken = jwtService.generateToken(userEmail);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(jwtToken);
        authResponse.setExpiresAt(jwtService.extractExpiration(jwtToken));
        return authResponse;
    }


    public AuthResponse loginUser(String userEmail, String userPassword) {
        User user = userRepository.findByUserEmail((userEmail)).orElse(null);
        if (user == null || !passwordEncoder.matches(userPassword, user.getUserPassword())) {
            throw new NotFoundException("Invalid email or password");
        }
        String jwtToken = jwtService.generateToken(userEmail);
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(jwtToken);
        authResponse.setExpiresAt(jwtService.extractExpiration(jwtToken));
        return authResponse;
    }

}
