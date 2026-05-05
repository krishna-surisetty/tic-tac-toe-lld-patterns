package com.example.tictactoe.game;

import com.example.tictactoe.model.Board;
import com.example.tictactoe.model.GameResult;
import com.example.tictactoe.model.Move;
import com.example.tictactoe.model.Player;
import com.example.tictactoe.observer.GameObserver;
import com.example.tictactoe.strategy.WinningStrategy;

import java.util.ArrayList;
import java.util.List;

public class TicTacToeGame {
    private final Board board;
    private final List<Player> players;
    private final List<GameObserver> observers = new ArrayList<>();
    private final WinningStrategy winningStrategy;
    private int currentTurn;
    private boolean gameOver;

    public TicTacToeGame(int boardSize, List<Player> players, WinningStrategy winningStrategy) {
        if (players == null || players.size() != 2) {
            throw new IllegalArgumentException("This example supports exactly two players");
        }
        this.board = new Board(boardSize);
        this.players = List.copyOf(players);
        this.winningStrategy = winningStrategy;
    }

    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }

    public GameResult makeMove(int row, int col) {
        if (gameOver) {
            throw new IllegalStateException("Game is already over");
        }

        Player player = players.get(currentTurn);
        Move move = new Move(player, row, col);
        board.placeMove(move);
        notifyMove(move);

        if (winningStrategy.isWinningMove(board, move)) {
            gameOver = true;
            GameResult result = GameResult.win(player);
            notifyGameOver(result);
            return result;
        }

        if (board.isFull()) {
            gameOver = true;
            GameResult result = GameResult.draw();
            notifyGameOver(result);
            return result;
        }

        currentTurn = (currentTurn + 1) % players.size();
        return GameResult.inProgress();
    }

    public Board getBoard() {
        return board;
    }

    private void notifyMove(Move move) {
        for (GameObserver observer : observers) {
            observer.onMove(move, board);
        }
    }

    private void notifyGameOver(GameResult result) {
        for (GameObserver observer : observers) {
            observer.onGameOver(result, board);
        }
    }
}
