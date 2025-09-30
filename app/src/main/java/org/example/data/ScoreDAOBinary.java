package org.example.data;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

import org.example.model.Score;

public class ScoreDAOBinary implements ScoreDAO {

    private File file;

    public ScoreDAOBinary(String fileName) {
        this.file = new File(fileName);
    }

    public void setFileName(String fileName) {
        file=new File(fileName);
    }

    @Override
    public Score loadScore() throws IOException {
        try(ObjectInputStream objectInputStream = 
            new ObjectInputStream(new FileInputStream(file))) {
                Score score = (Score)objectInputStream.readObject();
            return score;                 
        } catch (ClassNotFoundException e) {
            throw new IOException(e);
        }
    }

    @Override
    public void saveScore(Score score) throws IOException {
         try(ObjectOutputStream objectOutputStream = 
            new ObjectOutputStream(new FileOutputStream(file))) {
                objectOutputStream.writeObject(score);               
        }
    }
}
