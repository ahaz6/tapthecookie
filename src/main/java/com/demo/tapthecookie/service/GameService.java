package com.demo.tapthecookie.service;

import com.demo.tapthecookie.model.GameState;
import com.demo.tapthecookie.repository.GameStateRepository;
import org.springframework.stereotype.Service;

@Service
public class GameService {

    private static final int BASE_UPGRADE_COST = 50;

    private final GameStateRepository gameStateRepository;

    public GameService(GameStateRepository gameStateRepository) {
        this.gameStateRepository = gameStateRepository;
    }

    public GameState getOrCreate(Long userId) {
        return gameStateRepository.findByUserId(userId)
                .orElseGet(() -> gameStateRepository.save(new GameState(userId)));
    }

    public GameState click(Long userId) {
        GameState state = getOrCreate(userId);
        state.setClicks(state.getClicks() + 1);
        return gameStateRepository.save(state);
    }

    // Kosten steigen je Upgrade-Stufe: 50, 100, 150, ...
    public int upgradeCost(GameState state) {
        return BASE_UPGRADE_COST * (state.getUpgradeLevel() + 1);
    }

    public GameState upgrade(Long userId) {
        GameState state = getOrCreate(userId);
        int cost = upgradeCost(state);
        if (state.getClicks() >= cost) {
            state.setClicks(state.getClicks() - cost);
            state.setUpgradeLevel(state.getUpgradeLevel() + 1);
            state.setClicksPerSecond(state.getClicksPerSecond() + 1);
            gameStateRepository.save(state);
        }
        return state;
    }
}
