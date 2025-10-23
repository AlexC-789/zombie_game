package main.controller;

import jakarta.persistence.Entity;
import main.model.Score;
import main.repository.ScoreRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/leaderboard")
@CrossOrigin(origins = "")
public class LeaderboardController {
    private final ScoreRepository scoreRepository;

    public LeaderboardController(ScoreRepository scoreRepository) {
        this.scoreRepository = scoreRepository;
    }

    @PostMapping("/add")
    public Score add(@RequestBody Score score){
        return scoreRepository.save(score);
    }

    @GetMapping("/top")
    public List<Score> getTopScores(){
        return scoreRepository.findTop10ByOrderByPointsDesc();
    }
}
