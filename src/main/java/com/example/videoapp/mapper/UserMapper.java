package com.example.videoapp.mapper;

import com.example.videoapp.dto.UserResponse;
import com.example.videoapp.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public UserResponse toResponse(User user) {
        UserResponse response = new UserResponse();
        response.setId(user.getId());
        response.setName(user.getName());
        response.setEmail(user.getEmail());
        response.setPaymentAccount(user.getPaymentAccount());
        response.setCreatedAt(user.getCreatedAt());
        return response;
    }
}
