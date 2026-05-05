package com.example.tictactoe.observer;

import com.example.tictactoe.model.Board;
import com.example.tictactoe.model.GameResult;
import com.example.tictactoe.model.Move;

public interface GameObserver {
    void onMove(Move move, Board board);

    void onGameOver(GameResult result, Board board);
}
