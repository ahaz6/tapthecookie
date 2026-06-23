package com.demo.tapthecookie.repository;

import com.demo.tapthecookie.model.GameState;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GameStateRepository extends JpaRepository<GameState, Long> {
    Optional<GameState> findByUserId(Long userId);
}
