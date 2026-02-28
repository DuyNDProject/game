package com.example.game.service;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.game.dto.GameDto;
import com.example.game.mapper.GameMapper;
import com.example.game.model.CategoryModel;
import com.example.game.model.GameModel;
import com.example.game.model.GameReactionModel;
import com.example.game.model.UserModel;
import com.example.game.repository.CategoryRepo;
import com.example.game.repository.GameReactionRepo;
import com.example.game.repository.GameRepo;
import com.example.game.repository.UserRepo;

import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;

@Service
@AllArgsConstructor
@Transactional
public class GameService {
    private GameRepo gameRepo;
    private CategoryRepo categoryRepo;
    private UserRepo userRepo;
    private GameReactionRepo gameReactionRepo;
    private GameMapper gameMapper;

    public GameModel createGame(GameDto gameDto) {
        GameModel game = gameMapper.toEntity(gameDto);

        if (gameDto.getCategoryIdSelect() != null) {
            Set<CategoryModel> categories = new HashSet<>(
                    categoryRepo.findAllById(gameDto.getCategoryIdSelect()));
            game.setCategories(categories);
        }

        return gameRepo.save(game);
    }

    public List<GameModel> readAllGame() {
        return gameRepo.findAll();
    }

    public GameModel readGameById(Integer gameId) {
        return gameRepo.findById(gameId).orElse(null);
    }

    public GameModel updateGame(Integer gameId, GameDto gameDto) {

        GameModel hasGame = gameRepo.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found"));

        // MapStruct update field thường
        gameMapper.updateEntityFromDto(gameDto, hasGame);

        // update category
        if (gameDto.getCategoryIdSelect() != null) {

            hasGame.getCategories().clear();

            Set<CategoryModel> newCategories = new HashSet<>(
                    categoryRepo.findAllById(gameDto.getCategoryIdSelect()));

            hasGame.getCategories().addAll(newCategories);
        }

        return hasGame; // @Transactional → auto flush
    }

    public void deleteGame(Integer gameId) {
        GameModel game = gameRepo.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found"));

        // XÓA QUAN HỆ many-to-many
        game.getCategories().clear();

        // XÓA GAME
        gameRepo.delete(game);
    }

    public List<GameModel> searchByName(String keyword) {
        return gameRepo.findByGameNameContainingIgnoreCase(keyword);
    }

    public void increasePlayCount(Integer gameId) {
        GameModel game = gameRepo.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found"));

        game.setPlayCount(game.getPlayCount() + 1);
    }

    public void reactGame(Integer gameId, Integer userId, Integer reactionValue) {

        GameModel game = gameRepo.findById(gameId)
                .orElseThrow(() -> new RuntimeException("Game not found"));

        UserModel user = userRepo.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        GameReactionModel.GameReactionId id = new GameReactionModel.GameReactionId(userId, gameId);

        GameReactionModel reaction = gameReactionRepo.findById(id)
                .orElse(null);

        if (reaction == null) {
            reaction = new GameReactionModel();
            reaction.setUserId(userId);
            reaction.setGameId(gameId);
        }

        reaction.setUser(user);
        reaction.setGame(game);
        reaction.setReaction(reactionValue);

        gameReactionRepo.save(reaction);
    }

    public Map<String, Long> getReactionCount(Integer gameId) {

        long like = gameReactionRepo
                .countByGameIdAndReaction(gameId, 1);

        long dislike = gameReactionRepo
                .countByGameIdAndReaction(gameId, -1);

        Map<String, Long> result = new HashMap<>();
        result.put("like", like);
        result.put("dislike", dislike);

        return result;
    }

    public int getUserReaction(Integer gameId, Integer userId) {

        GameReactionModel.GameReactionId id = new GameReactionModel.GameReactionId(userId, gameId);

        return gameReactionRepo.findById(id)
                .map(GameReactionModel::getReaction)
                .orElse(0);
    }
}