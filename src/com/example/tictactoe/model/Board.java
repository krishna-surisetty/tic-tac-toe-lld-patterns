package com.example.tictactoe.model;

public class Board {
    private final Symbol[][] cells;

    public Board(int size) {
        this.cells = new Symbol[size][size];
        for (int row = 0; row < size; row++) {
            for (int col = 0; col < size; col++) {
                cells[row][col] = Symbol.EMPTY;
            }
        }
    }

    public int size() {
        return cells.length;
    }

    public boolean isCellEmpty(int row, int col) {
        return getSymbol(row, col) == Symbol.EMPTY;
    }

    public void placeMove(Move move) {
        if (!isWithinBounds(move.getRow(), move.getCol())) {
            throw new IllegalArgumentException("Move is outside the board");
        }
        if (!isCellEmpty(move.getRow(), move.getCol())) {
            throw new IllegalArgumentException("Cell is already occupied");
        }
        cells[move.getRow()][move.getCol()] = move.getPlayer().getSymbol();
    }

    public Symbol getSymbol(int row, int col) {
        if (!isWithinBounds(row, col)) {
            throw new IllegalArgumentException("Cell is outside the board");
        }
        return cells[row][col];
    }

    public boolean isFull() {
        for (int row = 0; row < size(); row++) {
            for (int col = 0; col < size(); col++) {
                if (cells[row][col] == Symbol.EMPTY) {
                    return false;
                }
            }
        }
        return true;
    }

    private boolean isWithinBounds(int row, int col) {
        return row >= 0 && row < size() && col >= 0 && col < size();
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        for (int row = 0; row < size(); row++) {
            for (int col = 0; col < size(); col++) {
                builder.append(symbolToText(cells[row][col]));
                if (col < size() - 1) {
                    builder.append(" | ");
                }
            }
            builder.append(System.lineSeparator());
        }
        return builder.toString();
    }

    private String symbolToText(Symbol symbol) {
        if (symbol == Symbol.EMPTY) {
            return " ";
        }
        return symbol.name();
    }
}
