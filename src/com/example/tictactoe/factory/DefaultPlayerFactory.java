package com.example.tictactoe.factory;

import com.example.tictactoe.model.Player;
import com.example.tictactoe.model.Symbol;

public class DefaultPlayerFactory implements PlayerFactory {
    @Override
    public Player createPlayer(String name, Symbol symbol) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Player name must not be blank");
        }
        if (symbol == Symbol.EMPTY) {
            throw new IllegalArgumentException("Player symbol cannot be EMPTY");
        }
        return new Player(name.trim(), symbol);
    }
}
