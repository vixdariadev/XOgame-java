package com.mygame.tictactoe.service;

import com.mygame.tictactoe.interfaces.GameInput;
import com.mygame.tictactoe.interfaces.Player;
import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.Mark;

public class HumanPlayer implements Player {
    private final GameInput input;

    public HumanPlayer(GameInput input) {
        this.input = input;
    }

    @Override
    public int getMove(Board board, Mark mark) {
        return input.readCell();
    }
}