package com.example.tictactoe.factory;

import com.example.tictactoe.model.Player;
import com.example.tictactoe.model.Symbol;

public interface PlayerFactory {
    Player createPlayer(String name, Symbol symbol);
}
