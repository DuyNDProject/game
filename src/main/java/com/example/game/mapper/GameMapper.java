package com.example.game.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.game.dto.GameDto;
import com.example.game.model.GameModel;

@Mapper(componentModel = "spring")
public interface GameMapper {
    // create
    @Mapping(target = "gameId", ignore = true)
    @Mapping(target = "categories", ignore = true)
    @Mapping(target = "playCount", ignore = true)
    @Mapping(target = "reactions", ignore = true)
    @Mapping(target = "comments", ignore = true)
    GameModel toEntity(GameDto dto);

    // update (map đè lên entity cũ)
    @Mapping(target = "gameId", ignore = true)
    @Mapping(target = "categories", ignore = true)
    @Mapping(target = "playCount", ignore = true)
    @Mapping(target = "reactions", ignore = true)
    @Mapping(target = "comments", ignore = true)
    void updateEntityFromDto(GameDto dto, @MappingTarget GameModel entity);
}
