package com.mygame.tictactoe.model;

import java.util.Arrays;

public class Board {
    private final Mark[] cells;

    public Board() {
        this.cells = new Mark[9];
        Arrays.fill(this.cells, Mark.EMPTY);
    }

    public Mark getMark(int cell) {
        validateCellIndex(cell);
        return cells[cell - 1];
    }

    public void setMark(int cell, Mark mark) {
        validateCellIndex(cell);
        cells[cell - 1] = mark;
    }

    public boolean isFull() {
        for (Mark cell : cells) {
            if (cell == Mark.EMPTY) {
                return false;
            }
        }
        return true;
    }

    private void validateCellIndex(int cell) {
        if (cell < 1 || cell > 9) {
            throw new IllegalArgumentException("Номер клітинки має бути від 1 до 9");
        }
    }
}