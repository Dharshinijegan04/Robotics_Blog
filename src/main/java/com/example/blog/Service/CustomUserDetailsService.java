package com.example.blog.Service;

import com.example.blog.Model.User;
import com.example.blog.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
            .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        String role = user.getRole();

        if (role == null || role.isEmpty()) {
            // fallback to default role if role is null or empty
            role = "USER";
        } else if (role.startsWith("ROLE_")) {
            role = role.substring(5); // strip "ROLE_" prefix
        }

        return org.springframework.security.core.userdetails.User.builder()
                .username(user.getUsername())
                .password(user.getPassword())
                .roles(role)  // pass role without "ROLE_" prefix here
                .build();
    }
}
