package com.example.game.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.game.dto.GameDto;
import com.example.game.model.GameModel;
import com.example.game.service.FileUploadService;
import com.example.game.service.GameService;

import jakarta.servlet.http.HttpSession;
import lombok.AllArgsConstructor;

@RestController
@AllArgsConstructor
@RequestMapping("/game")
@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
public class GameController {
    private GameService gameService;
    private FileUploadService fileUploadService;

    @PostMapping
    public ResponseEntity<GameModel> createGame(@RequestPart("game") GameDto gameDto,
            @RequestPart("file") MultipartFile file) {
        String indexPath = fileUploadService.uploadZip(file);
        gameDto.setGameFolder(indexPath);
        GameModel postGame = gameService.createGame(gameDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(postGame);
    }

    @GetMapping
    public ResponseEntity<List<GameModel>> readAllGame() {
        List<GameModel> getAllGame = gameService.readAllGame();
        return ResponseEntity.ok(getAllGame);
    }

    @GetMapping("/{gameId}")
    public ResponseEntity<GameModel> readGameById(@PathVariable Integer gameId) {
        GameModel getGameById = gameService.readGameById(gameId);
        return ResponseEntity.ok(getGameById);
    }

    @PutMapping("/{gameId}")
    public ResponseEntity<GameModel> updateGame(@PathVariable Integer gameId, @RequestPart("game") GameDto gameDto,
            @RequestPart("file") MultipartFile file) {
        String indexPath = fileUploadService.uploadZip(file);
        gameDto.setGameFolder(indexPath);
        GameModel updatedGame = gameService.updateGame(gameId, gameDto);
        return ResponseEntity.ok(updatedGame);
    }

    @DeleteMapping("/{gameId}")
    public ResponseEntity<String> deleteGame(@PathVariable Integer gameId) {
        gameService.deleteGame(gameId);
        return ResponseEntity.ok("Delete");
    }

    @GetMapping("/search")
    public ResponseEntity<List<GameModel>> searchGame(@RequestParam String keyword) {
        List<GameModel> games = gameService.searchByName(keyword);
        return ResponseEntity.ok(games);
    }

    @PostMapping("/{gameId}/play")
    public ResponseEntity<String> increasePlay(@PathVariable Integer gameId) {
        gameService.increasePlayCount(gameId);
        return ResponseEntity.ok("Play count increased");
    }

    @PostMapping("/{gameId}/react")
    public ResponseEntity<String> reactGame(
            @PathVariable Integer gameId,
            @RequestParam Integer reaction,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("USER_ID");

        if (userId == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Login required");
        }

        gameService.reactGame(gameId, userId, reaction);

        return ResponseEntity.ok("Reaction updated");
    }

    @GetMapping("/{gameId}/reaction-count")
    public ResponseEntity<?> getReactionCount(@PathVariable Integer gameId) {
        return ResponseEntity.ok(gameService.getReactionCount(gameId));
    }

    @GetMapping("/{gameId}/user-reaction")
    public ResponseEntity<?> getUserReaction(
            @PathVariable Integer gameId,
            HttpSession session) {

        Integer userId = (Integer) session.getAttribute("USER_ID");

        if (userId == null) {
            return ResponseEntity.ok(Map.of("reaction", 0));
        }

        int reaction = gameService.getUserReaction(gameId, userId);

        return ResponseEntity.ok(Map.of("reaction", reaction));
    }
}