package com.example.tictactoe.model;

public class GameResult {
    private final boolean gameOver;
    private final boolean win;
    private final boolean draw;
    private final Player winner;

    private GameResult(boolean gameOver, boolean win, boolean draw, Player winner) {
        this.gameOver = gameOver;
        this.win = win;
        this.draw = draw;
        this.winner = winner;
    }

    public static GameResult inProgress() {
        return new GameResult(false, false, false, null);
    }

    public static GameResult win(Player winner) {
        return new GameResult(true, true, false, winner);
    }

    public static GameResult draw() {
        return new GameResult(true, false, true, null);
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isWin() {
        return win;
    }

    public boolean isDraw() {
        return draw;
    }

    public Player getWinner() {
        return winner;
    }
}
