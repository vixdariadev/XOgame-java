package com.mygame.tictactoe;

import com.mygame.tictactoe.interfaces.GameDisplay;
import com.mygame.tictactoe.interfaces.GameInput;
import com.mygame.tictactoe.interfaces.GameRules;
import com.mygame.tictactoe.interfaces.Player;
import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.GameStatus;
import com.mygame.tictactoe.model.Mark;

public class GameController {
    private final Player human;
    private final Player computer;
    private final GameRules rules;
    private final GameDisplay display;
    private final GameInput input;
    private final Board board;

    public GameController(Player human,
                          Player computer,
                          GameRules rules,
                          GameDisplay display,
                          GameInput input,
                          Board board) {
        this.human = human;
        this.computer = computer;
        this.rules = rules;
        this.display = display;
        this.input = input;
        this.board = board;
    }

    public void playGame() {
        display.showWelcome();

        Mark humanMark = input.readMark();
        Mark computerMark = (humanMark == Mark.X) ? Mark.O : Mark.X;

        display.showMessage("Ви граєте за: " + humanMark + ". Комп'ютер грає за: " + computerMark);
        display.showBoard(board);

        Mark currentTurn = Mark.X; // Першим завжди ходить X

        while (rules.getStatus(board) == GameStatus.IN_PROGRESS) {
            boolean isHumanTurn = (currentTurn == humanMark);

            if (isHumanTurn) {
                int cell;
                while (true) {
                    cell = human.getMove(board, humanMark);
                    if (rules.isValidMove(board, cell)) {
                        break;
                    }
                    display.showMessage("Ця клітинка вже зайнята або некоректна! Спробуйте ще раз.");
                }
                board.setMark(cell, humanMark);
            } else {
                int cell = computer.getMove(board, computerMark);
                display.showMessage("Хід комп'ютера (" + computerMark + "): клітинка " + cell);
                board.setMark(cell, computerMark);
            }

            display.showBoard(board);
            currentTurn = (currentTurn == Mark.X) ? Mark.O : Mark.X;
        }

        GameStatus finalStatus = rules.getStatus(board);
        display.showResult(finalStatus, humanMark);
    }
}