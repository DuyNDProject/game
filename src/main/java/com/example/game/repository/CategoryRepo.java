package com.example.game.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.game.model.CategoryModel;

@Repository
public interface CategoryRepo extends JpaRepository<CategoryModel, Integer> {

}
