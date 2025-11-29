package com.codesoft.model;

import java.util.Random;

public class GameModel {
    private int targetNumber;
    private int attempts;
    private int maxAttempts;
    private int score;
    private int round;
    private boolean gameOver;
    private String message;
    private String playerName;

    public GameModel() {
        this.maxAttempts = 10;
        this.score = 0;
        this.round = 1;
        this.playerName = "Guest";
        resetGame();
    }

    public void resetGame() {
        Random rand = new Random();
        this.targetNumber = rand.nextInt(100) + 1;
        this.attempts = 0;
        this.gameOver = false;
        this.message = "Guess a number between 1 and 100!";
    }

    public void checkGuess(int guess) {
        if (gameOver)
            return;

        attempts++;
        if (guess == targetNumber) {
            score += (maxAttempts - attempts + 1) * 10;
            message = "Correct! The number was " + targetNumber + ".";
            gameOver = true;
        } else if (attempts >= maxAttempts) {
            message = "Game Over! You ran out of attempts. The number was " + targetNumber + ".";
            gameOver = true;
        } else if (guess < targetNumber) {
            message = "Too Low! Try again.";
        } else {
            message = "Too High! Try again.";
        }
    }

    public void nextRound() {
        round++;
        resetGame();
    }

    public int getAttemptsUsed() {
        return attempts;
    }

    public int getAttemptsRemaining() {
        return maxAttempts - attempts;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public String getMessage() {
        return message;
    }

    public int getScore() {
        return score;
    }

    public int getRound() {
        return round;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public String getPlayerName() {
        return playerName;
    }

    // Setters
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public void setMaxAttempts(int maxAttempts) {
        this.maxAttempts = maxAttempts;
    }
}
