package com.mygame.tictactoe.interfaces;

import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.Mark;

public interface Player {
    int getMove(Board board, Mark mark);
}