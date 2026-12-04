package com.mygame.tictactoe;

import com.mygame.tictactoe.interfaces.GameDisplay;
import com.mygame.tictactoe.interfaces.GameInput;
import com.mygame.tictactoe.interfaces.GameRules;
import com.mygame.tictactoe.interfaces.Player;
import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.service.ConsoleGameDisplay;
import com.mygame.tictactoe.service.ConsoleGameInput;
import com.mygame.tictactoe.service.HumanPlayer;
import com.mygame.tictactoe.service.RandomComputerPlayer;
import com.mygame.tictactoe.service.StandardGameRules;

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        GameRules rules = new StandardGameRules();
        GameInput input = new ConsoleGameInput();
        GameDisplay display = new ConsoleGameDisplay();

        Player human = new HumanPlayer(input);
        Player computer = new RandomComputerPlayer();

        GameController controller = new GameController(
                human,
                computer,
                rules,
                display,
                input,
                board
        );

        controller.playGame();
    }
}