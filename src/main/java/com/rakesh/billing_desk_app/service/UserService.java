package com.rakesh.billing_desk_app.service;

import com.rakesh.billing_desk_app.io.user.UserRequest;
import com.rakesh.billing_desk_app.io.user.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse register(UserRequest userRequest);
    List<UserResponse> getAll();
    String getRole(String email);
    void delete(String userId);
}
