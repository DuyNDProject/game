package com.example.game.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.game.model.GameModel;

@Repository
public interface GameRepo extends JpaRepository<GameModel, Integer> {
    List<GameModel> findByGameNameContainingIgnoreCase(String keyword);
}
