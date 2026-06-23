package com.demo.tapthecookie.controller;

import com.demo.tapthecookie.model.GameState;
import com.demo.tapthecookie.service.GameService;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.HashMap;
import java.util.Map;

@Controller
public class GameController {

    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/game";
    }

    @GetMapping("/game")
    public String game(HttpSession session, Model model) {
        Long userId = (Long) session.getAttribute("userId");
        GameState state = gameService.getOrCreate(userId);
        model.addAttribute("username", session.getAttribute("username"));
        model.addAttribute("state", state);
        model.addAttribute("upgradeCost", gameService.upgradeCost(state));
        return "game";
    }

    @PostMapping("/game/click")
    @ResponseBody
    public Map<String, Object> click(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        GameState state = gameService.click(userId);
        Map<String, Object> result = new HashMap<>();
        result.put("clicks", state.getClicks());
        return result;
    }

    @PostMapping("/game/upgrade")
    @ResponseBody
    public Map<String, Object> upgrade(HttpSession session) {
        Long userId = (Long) session.getAttribute("userId");
        GameState state = gameService.upgrade(userId);
        Map<String, Object> result = new HashMap<>();
        result.put("clicks", state.getClicks());
        result.put("clicksPerSecond", state.getClicksPerSecond());
        result.put("upgradeLevel", state.getUpgradeLevel());
        result.put("upgradeCost", gameService.upgradeCost(state));
        return result;
    }
}
