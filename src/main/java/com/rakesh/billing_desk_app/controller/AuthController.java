package com.rakesh.billing_desk_app.controller;

import com.rakesh.billing_desk_app.io.auth.AuthRequest;
import com.rakesh.billing_desk_app.io.auth.AuthResponse;
import com.rakesh.billing_desk_app.repository.UserRepository;
import com.rakesh.billing_desk_app.service.MyUserDetailService;
import com.rakesh.billing_desk_app.service.UserService;
import com.rakesh.billing_desk_app.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RequiredArgsConstructor
@RestController
public class AuthController {

    private final PasswordEncoder passwordEncoder;
    private final MyUserDetailService myUserDetailService;
    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtUtil jwtUtil;
    private final UserService userService;

    @PostMapping("/login")
    public AuthResponse login(@RequestBody AuthRequest authRequest) {
        String token = null;
        if(authenticate(authRequest.getEmail(), authRequest.getPassword())) {
            UserDetails userDetails = myUserDetailService.loadUserByUsername(authRequest.getEmail());
            token = jwtUtil.generateToken(userDetails);
        }
        String role = userService.getRole(authRequest.getEmail());
        return new AuthResponse(authRequest.getEmail(), role, token);
    }

    private boolean authenticate(String email, String password) {
        Authentication authentication = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(email, password));
        if(authentication.isAuthenticated()) {
            return true;
        }
        return false;
    }

    @PostMapping("/encode")
    public String encode(@RequestBody Map<String, String> request) {
        return passwordEncoder.encode(request.get("password"));
    }
}
