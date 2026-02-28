package com.example.game.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.game.model.UserModel;
import com.example.game.service.UserService;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/user")
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class UserController {
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserModel> createUser(@RequestBody UserModel userModel) {
        UserModel postUser = userService.createUser(userModel);
        return ResponseEntity.status(HttpStatus.CREATED).body(postUser);
    }

    @GetMapping
    public ResponseEntity<List<UserModel>> readAllUser() {
        List<UserModel> getAllUser = userService.readAllUser();
        return ResponseEntity.ok(getAllUser);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserModel> readUserById(@PathVariable Integer userId) {
        UserModel getUserById = userService.readUserById(userId);
        return ResponseEntity.ok(getUserById);
    }

    @PutMapping("/{userId}")
    public ResponseEntity<UserModel> updateUser(@PathVariable Integer userId, @RequestBody UserModel userModel) {
        UserModel putUser = userService.updateUser(userId, userModel);
        return ResponseEntity.ok(putUser);
    }

    @DeleteMapping("/{userId}")
    public ResponseEntity<String> deleteUser(@PathVariable Integer userId) {
        userService.deleteUser(userId);
        return ResponseEntity.ok("Delete");
    }

    @PostMapping("/login")
    public ResponseEntity<UserModel> login(@RequestBody UserModel userModel, HttpSession session) {
        UserModel user = userService.loginUser(
                userModel.getUsername(),
                userModel.getPassword());

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        session.setAttribute("USER_ID", user.getUserId());

        user.setPassword(null);

        return ResponseEntity.ok(user);
    }

    @GetMapping("/session")
    public ResponseEntity<UserModel> getSession(HttpSession session) {
        Integer userId = (Integer) session.getAttribute("USER_ID");

        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        UserModel user = userService.readUserById(userId);

        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }

        user.setPassword(null);
        return ResponseEntity.ok(user);
    }

    @PostMapping("/logout")
    public ResponseEntity<Void> logout(HttpSession session) {
        session.invalidate();
        return ResponseEntity.ok().build();
    }
}