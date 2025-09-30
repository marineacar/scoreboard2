package org.example.model;

import java.io.Serializable;

public class ScoreConfig implements Serializable {
    private int step = 1;

    public int getStep() {
        return step;
    }

    public void setStep(int step) {
        this.step = step;
    }
}
