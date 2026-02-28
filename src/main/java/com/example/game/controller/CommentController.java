package com.example.game.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.game.model.CommentModel;
import com.example.game.service.CommentService;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/game/{gameId}/comment")
@AllArgsConstructor
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class CommentController {

    private CommentService commentService;

    @GetMapping
    public ResponseEntity<List<CommentModel>> getComments(@PathVariable int gameId) {
        return ResponseEntity.ok(commentService.getCommentsByGame(gameId));
    }

    @PostMapping
    public ResponseEntity<CommentModel> createComment(
            @PathVariable int gameId,
            @RequestBody Map<String, String> body,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("USER_ID");
        if (userId == null) {
            return ResponseEntity.status(401).build();
        }

        CommentModel comment = commentService.createComment(
                userId,
                gameId,
                body.get("content"));

        return ResponseEntity.ok(comment);
    }

    @PutMapping("/{commentId}")
    public ResponseEntity<CommentModel> updateComment(
            @PathVariable int gameId,
            @PathVariable int commentId,
            @RequestBody Map<String, String> body,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("USER_ID");
        if (userId == null) {
            return ResponseEntity.status(401).build();
        }

        return ResponseEntity.ok(
                commentService.updateComment(
                        commentId,
                        userId,
                        body.get("content")));
    }

    @DeleteMapping("/{commentId}")
    public ResponseEntity<Void> deleteComment(
            @PathVariable int gameId,
            @PathVariable int commentId,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("USER_ID");
        if (userId == null) {
            return ResponseEntity.status(401).build();
        }

        commentService.deleteComment(commentId, userId);
        return ResponseEntity.ok().build();
    }
}