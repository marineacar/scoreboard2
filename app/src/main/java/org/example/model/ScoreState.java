package org.example.model;

public enum ScoreState {

    DRAW("Unentschieden"),    
    HOME_WIN("Heimsieg"),
    AWAY_WIN("Auswärtssieg");

    private String description;
 
    private ScoreState(String description) {
        this.description=description;
    }

    public String getDescription() {
        return description;
    }
}

