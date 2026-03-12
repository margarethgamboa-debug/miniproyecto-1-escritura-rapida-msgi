package escrituraRapida;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;
import javafx.util.Duration;

/*import javax.swing.*;*/

public class IShowSpeedController {

    @FXML private Label wordDisplay;
    @FXML private Label levelLabel;
    @FXML private Label feedbackLabel;
    @FXML private TextField inputField;
    @FXML private ProgressBar timerBar;
    @FXML private javafx.scene.layout.HBox gameOverButtons;
    @FXML private Button coButton;

    private String currentWord;
    private int currentLevel = 1;
    private double timeLeft;
    private double maxTimeAvailable = 20.0; // Empezamos en 20
    private Timeline timeline;
    private double valGameOver = 0;
    private static final int MAX_LEVEL = 5;

    @FXML
    public void initialize() {
        setupTimeline();
        startNewLevel();
        inputField.setOnAction(event -> checkInput()); // ENTER
    }

    private void setupTimeline() {
        timeline = new Timeline(new KeyFrame(Duration.seconds(0.1), event -> {
            timeLeft -= 0.1;
            updateUI();
            if (timeLeft <= 0) {
                gameOver();
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    private void startNewLevel() {
        // 1. Calcular la reducción de tiempo: cada 5 niveles restamos 2 segundos
        // El nivel 1-5 tiene 20s, 6-10 tiene 18s, etc.

        inputField.requestFocus();
        double reduccion = ((currentLevel - 1) / 5) * 2.0;
        maxTimeAvailable = 20.0 - reduccion;

        // 2. Aplicar el límite: si es menor a 2 segundos, lo dejamos en 2
        if (maxTimeAvailable < 2.0) {
            maxTimeAvailable = 2.0;
        }

        // 3. Configurar palabra y UI
        currentWord = WordBank.getWordForLevel(currentLevel);
        wordDisplay.setText(currentWord);
        levelLabel.setText(String.format("%02d", currentLevel));
        inputField.clear();

        timeLeft = maxTimeAvailable;
        updateUI();
        timeline.play();
    }

    private void updateUI() {
        double progress = timeLeft / maxTimeAvailable;
        timerBar.setProgress(progress);
        // Feedback visual: si el tiempo es bajo, la barra se pone roja
        if (timeLeft < 3.0) {
            timerBar.setStyle("-fx-accent: #f7768e;");
        } else {
            timerBar.setStyle("-fx-accent: #7aa2f7;");
        }
    }

    /**
     * Strict validation of user input.
     * Now considers case sensitivity and punctuation marks.
     */
    @FXML
    private void checkInput() {
        if (isCorrectWord()) {

            if (currentLevel >= MAX_LEVEL) {
                winGame();
                return;
            }


            currentLevel++;
            feedbackLabel.setText("¡Perfecto!");
            feedbackLabel.setStyle("-fx-text-fill: #9ece6a;");
            valGameOver = 0;
            startNewLevel();
        } else {
            feedbackLabel.setText("Incorrecto");
            feedbackLabel.setStyle("-fx-text-fill: #f7768e;");
        }
    }

    private void gameOver() {
        valGameOver = 1;
        checkInput();

        if(valGameOver == 1){
            timeline.stop();
            inputField.setEditable(false);
            wordDisplay.setText("FIN");
            feedbackLabel.setText("Llegaste al nivel " + currentLevel);
            feedbackLabel.setStyle("-fx-text-fill: #f7768e;");

            gameOverButtons.setVisible(true);
            coButton.setVisible(true);
        }

    }

    private void winGame() {
        timeline.stop();
        inputField.setEditable(false);

        wordDisplay.setText("¡GANASTE!");
        feedbackLabel.setText("Completaste los 45 niveles");
        feedbackLabel.setStyle("-fx-text-fill: #9ece6a;");

        gameOverButtons.setVisible(true); // mostrar botón reiniciar
        coButton.setVisible(false);
    }

    private boolean isCorrectWord() {
        String typedText = inputField.getText();
        return typedText.equals(currentWord);
    }

    @FXML
    private void restartGame() {
        currentLevel = 1;
        inputField.setEditable(true);
        gameOverButtons.setVisible(false);
        startNewLevel();
    }


    @FXML
    private void continueGame() {
        inputField.setEditable(true);
        gameOverButtons.setVisible(false);
        startNewLevel();
    }


}