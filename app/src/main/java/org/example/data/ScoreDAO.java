package org.example.data;

import java.io.IOException;

import org.example.model.Score;

public interface ScoreDAO {
    Score loadScore() throws IOException;
    void saveScore(Score score) throws IOException;
    void setFileName(String fileName);
}
