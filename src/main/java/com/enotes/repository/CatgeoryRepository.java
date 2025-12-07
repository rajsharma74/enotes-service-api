package com.enotes.repository;

import com.enotes.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CatgeoryRepository extends JpaRepository<Category, Integer> {
}
