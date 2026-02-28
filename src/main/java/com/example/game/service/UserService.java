package com.example.game.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.game.model.UserModel;
import com.example.game.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class UserService {
    private UserRepo userRepo;

    public UserModel createUser(UserModel userModel) {
        return userRepo.save(userModel);
    }

    public List<UserModel> readAllUser() {
        return userRepo.findAll();
    }

    public UserModel readUserById(Integer userId) {
        return userRepo.findById(userId).orElse(null);
    }

    public UserModel updateUser(Integer userId, UserModel userModel) {
        UserModel hasUser = userRepo.findById(userId).orElse(null);

        hasUser.setPassword(userModel.getPassword());

        return userRepo.save(hasUser);
    }

    public void deleteUser(Integer userId) {
        userRepo.deleteById(userId);
    }

    public UserModel loginUser(String username, String password) {
        return userRepo.findByUsernameAndPassword(username, password);
    }
}