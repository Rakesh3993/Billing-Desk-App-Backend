package com.rakesh.billing_desk_app.transformer;

import com.rakesh.billing_desk_app.entity.CategoryEntity;
import com.rakesh.billing_desk_app.entity.ItemEntity;
import com.rakesh.billing_desk_app.entity.UserEntity;
import com.rakesh.billing_desk_app.io.category.CategoryRequest;
import com.rakesh.billing_desk_app.io.category.CategoryResponse;
import com.rakesh.billing_desk_app.io.item.ItemRequest;
import com.rakesh.billing_desk_app.io.item.ItemResponse;
import com.rakesh.billing_desk_app.io.user.UserRequest;
import com.rakesh.billing_desk_app.io.user.UserResponse;

import java.util.UUID;

public class Transformer {
    public static CategoryEntity categoryRequestToCategoryEntity(CategoryRequest request) {
        return CategoryEntity.builder()
                .categoryId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .bgColor(request.getBgColor())
                .build();
    }

    public static CategoryResponse categoryEntityToCategoryResponse(CategoryEntity newEntity) {
        return CategoryResponse.builder()
                .categoryId(newEntity.getCategoryId())
                .name(newEntity.getName())
                .description(newEntity.getDescription())
                .bgColor(newEntity.getBgColor())
                .imgUrl(newEntity.getImgUrl())
                .createdAt(newEntity.getCreatedAt())
                .updatedAt(newEntity.getUpdatedAt())
                .build();
    }

    public static ItemResponse itemEntityToItemResponse(ItemEntity newEntity) {
        return ItemResponse.builder()
                .itemId(newEntity.getItemId())
                .name(newEntity.getName())
                .description(newEntity.getDescription())
                .categoryId(newEntity.getCategoryId())
                .imgUrl(newEntity.getImgUrl())
                .createdAt(newEntity.getCreatedAt())
                .updatedAt(newEntity.getUpdatedAt())
                .category(Transformer.categoryEntityToCategoryResponse(newEntity.getCategory()))
                .build();
    }

    public static ItemEntity itemRequestToItemEntity(ItemRequest request) {
        return ItemEntity.builder()
                .itemId(UUID.randomUUID().toString())
                .name(request.getName())
                .description(request.getDescription())
                .categoryId(request.getCategoryId())
                .build();
    }

    public static UserEntity userRequestToUserEntity(UserRequest userRequest) {
        return UserEntity.builder()
                .userId(UUID.randomUUID().toString())
                .name(userRequest.getName())
                .email(userRequest.getEmail())
                .password(userRequest.getPassword())
                .role(userRequest.getRole().toUpperCase())
                .build();
    }

    public static UserResponse userEntityToUserResponse(UserEntity userEntity) {
        return UserResponse.builder()
                .userId(userEntity.getUserId())
                .name(userEntity.getName())
                .email(userEntity.getEmail())
                .password(userEntity.getPassword())
                .role(userEntity.getRole())
                .createdAt(userEntity.getCreatedAt())
                .updatedAt(userEntity.getUpdatedAt())
                .build();
    }
}
