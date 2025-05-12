package com.sametkeskin.ecommerceapi.service;

import com.sametkeskin.ecommerceapi.model.User;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

public class UserDetailsService implements UserDetails {
    private final String userEmail;
    private final String userPassword;
    private final List<GrantedAuthority> authorities;

    public UserDetailsService(User user) {
        this.userEmail = user.getUserEmail();
        this.userPassword = user.getUserPassword();
        List<String> roleList = Arrays.asList("USER", "ADMIN");
        this.authorities = roleList.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public String getUsername() {
        return userEmail;
    }

    @Override
    public String getPassword() {
        return userPassword;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

}
