package com.example.tictactoe.observer;

import com.example.tictactoe.model.Board;
import com.example.tictactoe.model.GameResult;
import com.example.tictactoe.model.Move;

public class ConsoleLoggerObserver implements GameObserver {
    @Override
    public void onMove(Move move, Board board) {
        System.out.println(move.getPlayer().getName() + " placed " + move.getPlayer().getSymbol()
                + " at (" + move.getRow() + ", " + move.getCol() + ")");
        System.out.println(board);
    }

    @Override
    public void onGameOver(GameResult result, Board board) {
        if (result.isWin()) {
            System.out.println("Winner: " + result.getWinner().getName());
        } else if (result.isDraw()) {
            System.out.println("Game ended in a draw");
        }
    }
}
