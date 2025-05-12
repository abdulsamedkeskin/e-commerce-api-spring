package com.sametkeskin.ecommerceapi.service;


import com.sametkeskin.ecommerceapi.dto.UserDto;
import com.sametkeskin.ecommerceapi.exception.NotAuthorizedException;
import com.sametkeskin.ecommerceapi.exception.NotFoundException;
import com.sametkeskin.ecommerceapi.model.User;
import com.sametkeskin.ecommerceapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserService implements org.springframework.security.core.userdetails.UserDetailsService {

    private final UserRepository userRepository;
    private final ModelMapper modelMapper;

    public List<UserDto> getAllUsers() {
        List<User> users = userRepository.findAll();
        return users.stream().map(user -> modelMapper.map(user, UserDto.class)).toList();
    }


    public UserDto getUserById(UUID userId) {
        User user = userRepository.findById(userId).orElse(null);
        if (user == null) {
            throw new NotFoundException("User not found");
        }
        return modelMapper.map(user, UserDto.class);
    }


    @Override
    public UserDetailsService loadUserByUsername(String userEmail) throws NotFoundException {
        User userDetail = userRepository.findByUserEmail(userEmail).orElse(null);
        if (userDetail == null) {
            throw new NotFoundException("User not found.");
        }

        return new UserDetailsService(userDetail);
    }

    public UserDto getCurrentUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (!authentication.isAuthenticated()) {
            throw new NotAuthorizedException("User is not authenticated");
        }
        User user = userRepository.findByUserEmail(authentication.getName()).orElse(null);
        if (user == null) {
            throw new NotFoundException("User not found");
        }
        return modelMapper.map(user, UserDto.class);
    }

}
