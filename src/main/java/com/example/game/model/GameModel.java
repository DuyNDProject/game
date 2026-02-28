package com.example.game.model;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "game")
@Getter
@Setter
public class GameModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "game_id")
    private int gameId;

    @Column(name = "game_name", length = 255)
    private String gameName;

    @Column(name = "game_description", length = 255)
    private String gameDescription;

    @Column(name = "game_folder", length = 255)
    private String gameFolder;

    @Column(name = "game_avatar", length = 255)
    private String gameAvatar;

    @Column(name = "game_active")
    private Boolean gameActive;

    @Column(name = "play_count")
    private int playCount = 0;

    @ManyToMany
    @JoinTable(name = "category_relationship", joinColumns = @JoinColumn(name = "game_id"), inverseJoinColumns = @JoinColumn(name = "category_id"))
    @JsonIgnoreProperties("games")
    private Set<CategoryModel> categories = new HashSet<>();

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("game")
    private Set<GameReactionModel> reactions = new HashSet<>();

    @OneToMany(mappedBy = "game", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnoreProperties("game")
    private Set<CommentModel> comments = new HashSet<>();
}
