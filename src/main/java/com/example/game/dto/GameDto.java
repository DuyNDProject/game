package com.example.game.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class GameDto {
    private String gameName;
    private String gameDescription;
    private String gameFolder;
    private String gameAvatar;
    private Boolean gameActive;
    private List<Integer> categoryIdSelect;
}
