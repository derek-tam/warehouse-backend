package com.cybertel.warehouse.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.cybertel.warehouse.model.Role;
import com.cybertel.warehouse.model.UserAccount;
import com.cybertel.warehouse.repository.UserAccountRepository;

@Service
public class UserAccountService {

    private final UserAccountRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserAccountService(UserAccountRepository repo) {
        this.repo = repo;
    }

    public UserAccount createUser(String username, String rawPassword, Role role) {
        UserAccount user = new UserAccount(username, rawPassword, role);
        return repo.save(user);
    }

    public UserAccount authenticate(String username, String rawPassword) {
    	System.out.println("username=" + username + ";rawPassword=" + rawPassword);
        UserAccount user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

        // IMPORTANT: raw password vs stored hash
        if (!encoder.matches(rawPassword, user.getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }

        return user;
    }
    
    /*** Signup new user ***/
    public UserAccount signup(String username, String rawPassword, Role role) {
        if (repo.findByUsername(username).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        String hash = encoder.encode(rawPassword);
        UserAccount user = new UserAccount(username, hash, role);
        return repo.save(user);
    }
    
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
        System.out.println(encoder.encode("staff123"));
    }


}
