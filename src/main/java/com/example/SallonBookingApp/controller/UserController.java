package com.example.SallonBookingApp.controller;


import com.example.SallonBookingApp.model.User;
import com.example.SallonBookingApp.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

//    @Autowired
//    private UserRepository userRepository;

    private final UserService userService;


    @PostMapping("/api/users")
    public ResponseEntity<User> createUser(@RequestBody @Valid User user){
       User createdUser= userService.createUser(user);
       return new ResponseEntity<>(createdUser, HttpStatus.CREATED);
    }

    @GetMapping("/api/users")
    public ResponseEntity<List<User>> getUsers(){
        List<User> users= userService.getAllUser();
        return  new ResponseEntity<>(users,HttpStatus.OK);
    }

    @GetMapping("api/users/{id}")
    public ResponseEntity<User> getUserById(@PathVariable Long id) throws Exception {
       User user= userService.getUserById(id);
       return new ResponseEntity<>(user,HttpStatus.OK);
    }

    @PutMapping("api/users/{id}")
    public ResponseEntity<User> updateUser(@PathVariable Long id, @RequestBody User user) throws Exception {
     User updatedUser= userService.updateUser(id,user);
     return  new ResponseEntity<>(updatedUser, HttpStatus.OK);
    }


    @DeleteMapping("api/users/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable Long id) throws Exception {
      userService.deleteUser(id);

      return new ResponseEntity<>("User Deleted Successfully", HttpStatus.ACCEPTED);
    }
}
