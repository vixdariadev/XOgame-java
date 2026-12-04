package com.mygame.tictactoe.interfaces;

import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.GameStatus;

public interface GameRules {
    boolean isValidMove(Board board, int cell);
    GameStatus getStatus(Board board);
}