package com.mygame.tictactoe.interfaces;

import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.GameStatus;
import com.mygame.tictactoe.model.Mark;

public interface GameDisplay {
    void showWelcome();
    void showBoard(Board board);
    void showMessage(String message);
    void showResult(GameStatus status, Mark humanMark);
}