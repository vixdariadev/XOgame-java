package com.mygame.tictactoe.interfaces;

import com.mygame.tictactoe.model.Mark;

public interface GameInput {
    Mark readMark();
    int readCell();
}