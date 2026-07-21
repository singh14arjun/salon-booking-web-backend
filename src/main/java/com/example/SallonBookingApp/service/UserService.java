package com.example.SallonBookingApp.service;

import com.example.SallonBookingApp.model.User;

import java.util.List;

public interface UserService {

    User createUser(User user);
    User getUserById(Long id);
    List<User> getAllUser();
    void deleteUser(Long id);
    User updateUser(Long id,User user);
}
