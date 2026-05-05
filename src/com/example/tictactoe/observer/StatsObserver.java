package com.example.tictactoe.observer;

import com.example.tictactoe.model.Board;
import com.example.tictactoe.model.GameResult;
import com.example.tictactoe.model.Move;

public class StatsObserver implements GameObserver {
    private int movesPlayed;

    @Override
    public void onMove(Move move, Board board) {
        movesPlayed++;
    }

    @Override
    public void onGameOver(GameResult result, Board board) {
        System.out.println("Moves played: " + movesPlayed);
    }
}
