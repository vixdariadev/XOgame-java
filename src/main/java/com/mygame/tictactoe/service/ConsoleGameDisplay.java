package com.mygame.tictactoe.service;

import com.mygame.tictactoe.interfaces.GameDisplay;
import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.GameStatus;
import com.mygame.tictactoe.model.Mark;

public class ConsoleGameDisplay implements GameDisplay {

    @Override
    public void showWelcome() {
        System.out.println("=== ХРЕСТИКИ-НУЛИКИ ===");
        System.out.println("Нумерація клітинок на полі:");
        System.out.println(" 1 | 2 | 3 ");
        System.out.println("---+---+---");
        System.out.println(" 4 | 5 | 6 ");
        System.out.println("---+---+---");
        System.out.println(" 7 | 8 | 9 ");
        System.out.println();
    }

    @Override
    public void showBoard(Board board) {
        System.out.println();
        for (int row = 0; row < 3; row++) {
            int c1 = row * 3 + 1;
            int c2 = row * 3 + 2;
            int c3 = row * 3 + 3;
            System.out.printf(" %s | %s | %s %n",
                    formatCell(board, c1),
                    formatCell(board, c2),
                    formatCell(board, c3));
            if (row < 2) {
                System.out.println("---+---+---");
            }
        }
        System.out.println();
    }

    private String formatCell(Board board, int cell) {
        Mark mark = board.getMark(cell);
        return mark == Mark.EMPTY ? String.valueOf(cell) : mark.name();
    }

    @Override
    public void showMessage(String message) {
        System.out.println(message);
    }

    @Override
    public void showResult(GameStatus status, Mark humanMark) {
        if (status == GameStatus.DRAW) {
            System.out.println("Нічия! Вільних клітинок більше немає.");
            return;
        }

        // --- Початок моїх змін: універсальний вивід переможця для обох режимів гри ---
        // Раніше тут писало "Ви перемогли / Ви програли", що некоректно для режиму Комп'ютер проти Комп'ютера
        Mark winnerMark = (status == GameStatus.X_WON) ? Mark.X : Mark.O;
        System.out.println("Гра завершена! Переміг гравець " + winnerMark + "!");
        // --- Кінець моїх змін ---
    }
}