package com.example.tictactoe;

import com.example.tictactoe.factory.DefaultPlayerFactory;
import com.example.tictactoe.factory.PlayerFactory;
import com.example.tictactoe.game.TicTacToeGame;
import com.example.tictactoe.model.GameResult;
import com.example.tictactoe.model.Player;
import com.example.tictactoe.model.Symbol;
import com.example.tictactoe.observer.ConsoleLoggerObserver;
import com.example.tictactoe.observer.StatsObserver;
import com.example.tictactoe.strategy.RowColumnDiagonalWinningStrategy;

import java.util.List;

public class App {
    public static void main(String[] args) {
        PlayerFactory factory = new DefaultPlayerFactory();
        Player player1 = factory.createPlayer("Alice", Symbol.X);
        Player player2 = factory.createPlayer("Bob", Symbol.O);

        TicTacToeGame game = new TicTacToeGame(
                3,
                List.of(player1, player2),
                new RowColumnDiagonalWinningStrategy()
        );

        game.addObserver(new ConsoleLoggerObserver());
        game.addObserver(new StatsObserver());

        play(game, 0, 0); // Alice
        play(game, 1, 0); // Bob
        play(game, 0, 1); // Alice
        play(game, 1, 1); // Bob
        play(game, 0, 2); // Alice wins
    }

    private static void play(TicTacToeGame game, int row, int col) {
        GameResult result = game.makeMove(row, col);
        if (result.isGameOver()) {
            System.out.println("Final board:");
            System.out.println(game.getBoard());
        }
    }
}
