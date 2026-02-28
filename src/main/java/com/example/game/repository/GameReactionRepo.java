package com.example.game.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.game.model.GameReactionModel;

public interface GameReactionRepo
        extends JpaRepository<GameReactionModel, GameReactionModel.GameReactionId> {

    long countByGameIdAndReaction(Integer gameId, Integer reaction);
}
