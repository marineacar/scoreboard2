package org.example.controller;

import java.io.File;
import java.io.IOException;

import org.example.data.ScoreDAO;
import org.example.data.ScoreDAOBinary;
import org.example.model.Score;
import org.example.model.ScoreConfig;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.stage.FileChooser;
import javafx.stage.FileChooser.ExtensionFilter;

public class ScoreboardController {

    @FXML
    TabPane root;

    @FXML
    private Label scoreLabel;

    @FXML
    private Label scoreStateLabel;

    @FXML
    private Button resetButton;

    @FXML
    private TextField stepTextField;

    // Model
    private Score score;
    private ScoreConfig scoreConfig;

    // Data
    private String fileName = "score.bin";
    private ScoreDAO scoreDAO;

    @FXML
    void initialize() {
        scoreConfig = new ScoreConfig();
        score = new Score(scoreConfig);

        scoreDAO = new ScoreDAOBinary(fileName);
        updateView(true);
    }

    public void handleLoadScore() {
        System.out.println("Load");
        // Versuche von Datei zu lesen und Score wiederherzustellen
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Open Scoreboard File");
        fileChooser.getExtensionFilters().addAll(new ExtensionFilter("Binary Files", "*.bin"));
        File selectedFile = fileChooser.showOpenDialog(root.getScene().getWindow());
        if (selectedFile != null) {
            try {
                scoreDAO.setFileName(selectedFile.getAbsolutePath());
                score = scoreDAO.loadScore();
                scoreConfig = score.getScoreConfig();
                // Wenn es klappt aktualisiere die View
                updateView(false);
            } catch (IOException e) {
                // Wenn es nicht klappt, dann informiere den Nutzer
                Alert loadError = getAlert("Load Error",
                        "Cannot read object from file",
                        fileName,
                        AlertType.ERROR);
                loadError.showAndWait();
            }
        }
    }

    public void handleSaveScore() {
        System.out.println("Save");
        // Versuche das akt. Score-Objekt in der Datei zu speichern
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Save Scoreboard File");
        fileChooser.getExtensionFilters().addAll(new ExtensionFilter("Binary Files", "*.bin"));
        File selectedFile = fileChooser.showSaveDialog(root.getScene().getWindow());
        if (selectedFile != null) {
            try {
                scoreDAO.setFileName(selectedFile.getAbsolutePath());
                scoreDAO.saveScore(score);
                // Wenn es geht informiere den Nutzer über den Erfolg!
                Alert saveSuccess = getAlert("Saved Score", "Successful", fileName, AlertType.INFORMATION);
                saveSuccess.showAndWait();
                // TODO update View ggf. noch nötig. (enable load button?)
            } catch (IOException e) {
                // Wenn es nicht geht, informiere den Nutzer.
                Alert loadError = getAlert("Save Error",
                        "Cannot write object to file",
                        fileName,
                        AlertType.ERROR);
                loadError.showAndWait();
                e.printStackTrace();

            }
        }
    }

    public void handleUpHome() {
        score.upHome();
        updateView(false);
    }

    public void handleUpAway() {
        score.upAway();
        updateView(false);
    }

    public void handleSetConfig() {
        String input = stepTextField.getText();
        try {
            int newStep = Integer.parseInt(input);
            if (newStep < 0 || newStep > 10)
                throw new NumberFormatException();
            scoreConfig.setStep(newStep);
            updateView(false);
            getAlert("New Config", "Config set successfully", "", AlertType.INFORMATION).showAndWait();
        } catch (NumberFormatException e) {
            Alert alert = getAlert("Invalid Configuration", "Invalid Step Size!",
                    "Please enter a positive number <= 10!", AlertType.ERROR);
            alert.showAndWait();
        }
    }

    public void handleReset() {

        Alert alert = getAlert("Reset Confirmation", "Do you really want to reset the score?", "Choose your option:",
                AlertType.CONFIRMATION);
        alert.showAndWait();

        ButtonType clickedButton = alert.getResult();
        if (clickedButton.equals(ButtonType.OK)) {
            score.reset();
            updateView(true);
        }
    }

    public void handleScoreColor(MouseEvent event) {
        if (event.getEventType().equals(MouseEvent.MOUSE_ENTERED))
            scoreLabel.setTextFill(Color.CHOCOLATE);
        else
            scoreLabel.setTextFill(Color.BLUE);
    }

    private void updateView(boolean disableResetButton) {
        resetButton.setDisable(disableResetButton);
        String stateDescription = score.getCurrentScoreState().getDescription();
        scoreLabel.setText(score.toString());
        scoreStateLabel.setText(stateDescription);
        stepTextField.setText(String.valueOf(scoreConfig.getStep()));
    }

    private Alert getAlert(String title, String header, String content, AlertType alertType) {
        Alert alert = new Alert(alertType);
        alert.setTitle(title);
        alert.setHeaderText(header);
        alert.setContentText(content);
        return alert;
    }
}
