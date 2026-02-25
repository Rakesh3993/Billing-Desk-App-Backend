package com.rakesh.billing_desk_app.service.impl;

import com.rakesh.billing_desk_app.entity.UserEntity;
import com.rakesh.billing_desk_app.io.user.UserRequest;
import com.rakesh.billing_desk_app.io.user.UserResponse;
import com.rakesh.billing_desk_app.repository.UserRepository;
import com.rakesh.billing_desk_app.service.UserService;
import com.rakesh.billing_desk_app.transformer.Transformer;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserResponse register(UserRequest userRequest) {
        UserEntity userEntity = Transformer.userRequestToUserEntity(userRequest);
        userEntity.setPassword(passwordEncoder.encode(userEntity.getPassword()));
        userEntity = userRepository.save(userEntity);
        return Transformer.userEntityToUserResponse(userEntity);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(user -> Transformer.userEntityToUserResponse(user))
                .toList();
    }

    @Override
    public String getRole(String email) {
        UserEntity userEntity = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("email not found"));
        return userEntity.getRole();
    }

    @Override
    public void delete(String userId) {
        UserEntity existingUser = userRepository.findByUserId(userId)
                .orElseThrow(() -> new RuntimeException("user not found"));
        userRepository.delete(existingUser);
    }
}
