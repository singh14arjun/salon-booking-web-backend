package com.example.SallonBookingApp.repository;

import com.example.SallonBookingApp.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {

}
