package com.example.SallonBookingApp.service.impl;

import com.example.SallonBookingApp.exception.UserException;
import com.example.SallonBookingApp.model.User;
import com.example.SallonBookingApp.repository.UserRepository;
import com.example.SallonBookingApp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public User createUser(User user) {
        return userRepository.save(user);
    }

    @Override
    public User getUserById(Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isPresent()) {
            return userOptional.get();
        }
        throw new UserException("User not found");
    }

    @Override
    public List<User> getAllUser() {
        return userRepository.findAll();
    }

    @Override
    public void deleteUser(Long id) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            throw new UserException("User not found with id " + id);
        }
        userRepository.deleteById(id);
    }

    @Override
    public User updateUser(Long id, User user) {
        Optional<User> userOptional = userRepository.findById(id);
        if (userOptional.isEmpty()) {
            throw new UserException("User not found with id " + id);
        }

        User user1 = userOptional.get();
        user1.setFullName(user.getFullName());
        user1.setEmail(user.getEmail());
        user1.setPhone(user.getPhone());
        user1.setRole(user.getRole());

        return userRepository.save(user1);
    }
}
