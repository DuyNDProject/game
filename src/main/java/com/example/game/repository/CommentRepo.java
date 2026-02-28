package com.example.game.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.game.model.CommentModel;

public interface CommentRepo extends JpaRepository<CommentModel, Integer> {

    List<CommentModel> findByGame_GameIdOrderByCreatedAtDesc(int gameId);
}