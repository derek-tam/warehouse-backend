package com.cybertel.warehouse.controller;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cybertel.warehouse.dto.JwtResponse;
import com.cybertel.warehouse.dto.LoginRequest;
import com.cybertel.warehouse.model.Role;
import com.cybertel.warehouse.model.UserAccount;
import com.cybertel.warehouse.security.JwtUtil;
import com.cybertel.warehouse.service.UserAccountService;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "http://localhost:5173") // allow Vite frontend
public class AuthController {

    private final UserAccountService userService;
    private final JwtUtil jwtUtil;

    public AuthController(UserAccountService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    /*** LOGIN ***/
    @PostMapping("/login")
    public JwtResponse login(@RequestBody LoginRequest request) {
        UserAccount user = userService.authenticate(
                request.getUsername(),
                request.getPassword()
        );

        String token = jwtUtil.generateToken(user.getUsername(), user.getRole());
        return new JwtResponse(token, user.getRole().name());
    }

    /*** SIGNUP ***/
    @PostMapping("/signup")
    public String signup(@RequestBody LoginRequest request) {
        // Use role if provided; default to WAREHOUSE_STAFF
        Role role = (request.getRole() != null) ? Role.valueOf(request.getRole()) : Role.WAREHOUSE_STAFF;
        userService.signup(request.getUsername(), request.getPassword(), role);
        return "success";
    }

    /*** FORGOT PASSWORD (stub for POC) ***/
    
    @PostMapping("/forgot-password")
    public Map<String, String> forgotPassword(@RequestBody LoginRequest request) {
        Map<String, String> resp = new HashMap<>();
        resp.put("status", "reset-link-sent");
        return resp;
    }


}
