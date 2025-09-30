package org.example.model;

import java.io.Serializable;

public class Score implements Serializable{
    private int home;
    private int away;
    private ScoreConfig scoreConfig;

    public Score(ScoreConfig scoreConfig) {
        this.home=0;
        this.away=0;
        this.scoreConfig = scoreConfig;
    }
    public Score(int home, int away, ScoreConfig scoreConfig) {
        this.home = home;
        this.away = away;
        this.scoreConfig = scoreConfig;
    }

    public ScoreState getCurrentScoreState() {
        if (home==away) return ScoreState.DRAW;
        if (home>away) return ScoreState.HOME_WIN;
        else return ScoreState.AWAY_WIN;
    }

    public void upHome() {
        home+=scoreConfig.getStep();
    }

    public void upAway() {
        away+=scoreConfig.getStep();
    }

    public int getHome() {
        return home;
    }
    public void setHome(int home) {
        this.home = home;
    }
    public int getAway() {
        return away;
    }
    public void setAway(int away) {
        this.away = away;
    }

    public String toString() {
        return home + ":" + away;
    }

    public void reset() {
        this.home=0;
        this.away=0;
    }
    
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + home;
        result = prime * result + away;
        return result;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Score other = (Score) obj;
        if (home != other.home)
            return false;
        if (away != other.away)
            return false;
        return true;
    }
    public ScoreConfig getScoreConfig() {
        return scoreConfig;
    }
    

}
