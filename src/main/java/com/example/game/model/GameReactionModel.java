package com.example.game.model;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "game_reaction")
@IdClass(GameReactionModel.GameReactionId.class)
@Getter
@Setter
public class GameReactionModel {
    @Id
    @Column(name = "user_id")
    private int userId;

    @Id
    @Column(name = "game_id")
    private int gameId;

    @Column(name = "reaction")
    private int reaction;

    @ManyToOne
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private UserModel user;

    @ManyToOne
    @JoinColumn(name = "game_id", insertable = false, updatable = false)
    private GameModel game;

    /*
     * Static inner class làm composite key
     */
    @Getter
    @Setter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class GameReactionId implements Serializable {
        private int userId;
        private int gameId;
    }
}
