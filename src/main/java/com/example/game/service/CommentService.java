package com.example.game.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.example.game.model.CommentModel;
import com.example.game.model.GameModel;
import com.example.game.model.UserModel;
import com.example.game.repository.CommentRepo;
import com.example.game.repository.GameRepo;
import com.example.game.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class CommentService {

    private CommentRepo commentRepo;
    private UserRepo userRepo;
    private GameRepo gameRepo;

    public List<CommentModel> getCommentsByGame(int gameId) {
        return commentRepo.findByGame_GameIdOrderByCreatedAtDesc(gameId);
    }

    public CommentModel createComment(int userId, int gameId, String content) {

        UserModel user = userRepo.findById(userId).orElseThrow();
        GameModel game = gameRepo.findById(gameId).orElseThrow();

        CommentModel comment = new CommentModel();
        comment.setContent(content);
        comment.setCreatedAt(LocalDateTime.now());
        comment.setUser(user);
        comment.setGame(game);

        return commentRepo.save(comment);
    }

    public CommentModel updateComment(int commentId, int userId, String content) {

        CommentModel comment = commentRepo.findById(commentId).orElseThrow();

        if (comment.getUser().getUserId() != userId) {
            throw new RuntimeException("You cannot edit this comment");
        }

        comment.setContent(content);
        comment.setUpdatedAt(LocalDateTime.now());

        return commentRepo.save(comment);
    }

    public void deleteComment(int commentId, int userId) {

        CommentModel comment = commentRepo.findById(commentId).orElseThrow();

        if (comment.getUser().getUserId() != userId) {
            throw new RuntimeException("You cannot delete this comment");
        }

        commentRepo.delete(comment);
    }
}