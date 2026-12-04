package com.mygame.tictactoe.service;

import com.mygame.tictactoe.interfaces.GameRules;
import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.GameStatus;
import com.mygame.tictactoe.model.Mark;

public class StandardGameRules implements GameRules {

    private static final int[][] WINNING_LINES = {
            {1, 2, 3}, {4, 5, 6}, {7, 8, 9}, // рядки
            {1, 4, 7}, {2, 5, 8}, {3, 6, 9}, // стовпці
            {1, 5, 9}, {3, 5, 7}             // діагоналі
    };

    @Override
    public boolean isValidMove(Board board, int cell) {
        if (cell < 1 || cell > 9) {
            return false;
        }
        return board.getMark(cell) == Mark.EMPTY;
    }

    @Override
    public GameStatus getStatus(Board board) {
        for (int[] line : WINNING_LINES) {
            Mark m1 = board.getMark(line[0]);
            Mark m2 = board.getMark(line[1]);
            Mark m3 = board.getMark(line[2]);

            if (m1 != Mark.EMPTY && m1 == m2 && m2 == m3) {
                return m1 == Mark.X ? GameStatus.X_WON : GameStatus.O_WON;
            }
        }

        if (board.isFull()) {
            return GameStatus.DRAW;
        }

        return GameStatus.IN_PROGRESS;
    }
}