package org.example.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ScoreTest {

    ScoreConfig scoreConfig;
    Score initialScore;

    @BeforeEach
    void setUp() {        
        scoreConfig = new ScoreConfig();
        initialScore = new Score(scoreConfig);
    }

    @Test
    void testUpHome() {
        int step = scoreConfig.getStep();
        int home = initialScore.getHome();
        initialScore.upHome();
        assertEquals(home+step, initialScore.getHome());
    }

    
    @Test
    void testUpAway() {
        int step = scoreConfig.getStep();
        int away = initialScore.getAway();
        initialScore.upAway();
        assertEquals(away+step, initialScore.getAway());
    }

    @Test
    void testReset() {
        int expectedInitHome = initialScore.getHome();
        int expectedInitAway = initialScore.getAway();
        initialScore.setHome(-1);
        initialScore.setHome(-1);
        initialScore.reset();
        assertEquals(expectedInitHome,initialScore.getHome());
        assertEquals(expectedInitAway,initialScore.getAway());
    }

    @Test
    void testGetCurrentScoreStateDraw() {
        Score score = new Score(3, 3, new ScoreConfig());
        ScoreState actualScoreState = score.getCurrentScoreState();
        assertEquals(ScoreState.DRAW, actualScoreState);
    }
    @Test
    void testGetCurrentScoreStateHomeWin() {
        Score score = new Score(4, 3, new ScoreConfig());
        ScoreState actualScoreState = score.getCurrentScoreState();
        assertEquals(ScoreState.HOME_WIN, actualScoreState);
    }
    @Test
    void testGetCurrentScoreStateAwayWin() {
        Score score = new Score(3, 4, new ScoreConfig());
        ScoreState actualScoreState = score.getCurrentScoreState();
        assertEquals(ScoreState.AWAY_WIN, actualScoreState);
    }
}
