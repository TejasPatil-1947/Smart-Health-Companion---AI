package com.Tracker.Services.Impl;

import com.Tracker.Entity.CustomUserDetails;
import com.Tracker.Entity.User;
import com.Tracker.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;


@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {

        User user = userRepository.findByEmail(email).orElseThrow(() -> new UsernameNotFoundException("User with email not found.. " + email));

        return org.springframework.security.core.userdetails.User
                    .builder()
                    .username(user.getEmail())
                    .password(user.getPassword())
                    .roles(getRoles(user))
                    .build();

    }

    private String getRoles (User user){
        if(user.getRole() == null){
            return "USER";
        }
        return user.getRole().name();
    }
}
