package com.example.tictactoe.strategy;

import com.example.tictactoe.model.Board;
import com.example.tictactoe.model.Move;
import com.example.tictactoe.model.Symbol;

public class RowColumnDiagonalWinningStrategy implements WinningStrategy {
    @Override
    public boolean isWinningMove(Board board, Move move) {
        Symbol symbol = move.getPlayer().getSymbol();
        return isWinningRow(board, move.getRow(), symbol)
                || isWinningColumn(board, move.getCol(), symbol)
                || isWinningPrimaryDiagonal(board, symbol)
                || isWinningSecondaryDiagonal(board, symbol);
    }

    private boolean isWinningRow(Board board, int row, Symbol symbol) {
        for (int col = 0; col < board.size(); col++) {
            if (board.getSymbol(row, col) != symbol) {
                return false;
            }
        }
        return true;
    }

    private boolean isWinningColumn(Board board, int col, Symbol symbol) {
        for (int row = 0; row < board.size(); row++) {
            if (board.getSymbol(row, col) != symbol) {
                return false;
            }
        }
        return true;
    }

    private boolean isWinningPrimaryDiagonal(Board board, Symbol symbol) {
        for (int index = 0; index < board.size(); index++) {
            if (board.getSymbol(index, index) != symbol) {
                return false;
            }
        }
        return true;
    }

    private boolean isWinningSecondaryDiagonal(Board board, Symbol symbol) {
        int lastIndex = board.size() - 1;
        for (int index = 0; index < board.size(); index++) {
            if (board.getSymbol(index, lastIndex - index) != symbol) {
                return false;
            }
        }
        return true;
    }
}
