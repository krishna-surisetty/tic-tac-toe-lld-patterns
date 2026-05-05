package com.example.tictactoe.strategy;

import com.example.tictactoe.model.Board;
import com.example.tictactoe.model.Move;

public interface WinningStrategy {
    boolean isWinningMove(Board board, Move move);
}
