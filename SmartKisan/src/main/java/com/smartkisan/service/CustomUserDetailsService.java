package com.smartkisan.service;

import com.smartkisan.model.User;
import com.smartkisan.repository.UserRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomUserDetailsService implements UserDetailsService {
    private final UserRepository repo;
    public CustomUserDetailsService(UserRepository repo){this.repo=repo;}
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
        User u=repo.findByEmailIgnoreCase(username).orElseThrow(()->new UsernameNotFoundException("User not found"));
        return new org.springframework.security.core.userdetails.User(
            u.getEmail(),u.getPassword(),u.isEnabled(),true,true,true,
            List.of(new SimpleGrantedAuthority("ROLE_"+u.getRole().name()))
        );
    }
}
