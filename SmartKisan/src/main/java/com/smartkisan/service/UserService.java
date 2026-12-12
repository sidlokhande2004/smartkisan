package com.smartkisan.service;

import com.smartkisan.model.Role;
import com.smartkisan.model.User;
import com.smartkisan.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class UserService {
    private final UserRepository repo; private final PasswordEncoder encoder;
    public UserService(UserRepository repo,PasswordEncoder encoder){this.repo=repo;this.encoder=encoder;}
    @Transactional
    public User registerFarmer(User u){
        String email=u.getEmail().trim().toLowerCase();
        if(repo.existsByEmailIgnoreCase(email)) throw new IllegalArgumentException("An account with this email already exists.");
        u.setEmail(email); u.setRole(Role.FARMER); u.setPassword(encoder.encode(u.getPassword())); u.setEnabled(true);
        return repo.save(u);
    }
}
