package com.mygame.tictactoe.service;

import com.mygame.tictactoe.interfaces.Player;
import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.Mark;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomComputerPlayer implements Player {
    private final Random random;

    public RandomComputerPlayer() {
        this.random = new Random();
    }

    @Override
    public int getMove(Board board, Mark mark) {
        List<Integer> freeCells = new ArrayList<>();
        for (int cell = 1; cell <= 9; cell++) {
            if (board.getMark(cell) == Mark.EMPTY) {
                freeCells.add(cell);
            }
        }
        if (freeCells.isEmpty()) {
            throw new IllegalStateException("Немає вільних клітинок для ходу комп'ютера");
        }
        return freeCells.get(random.nextInt(freeCells.size()));
    }
}