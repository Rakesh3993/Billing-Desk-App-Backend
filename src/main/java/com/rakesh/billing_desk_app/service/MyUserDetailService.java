package com.rakesh.billing_desk_app.service;

import com.rakesh.billing_desk_app.entity.UserEntity;
import com.rakesh.billing_desk_app.entity.UsersPrincipal;
import com.rakesh.billing_desk_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MyUserDetailService implements UserDetailsService {
    private final UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        UserEntity user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("email not found"));
        return new UsersPrincipal(user);
    }
}
