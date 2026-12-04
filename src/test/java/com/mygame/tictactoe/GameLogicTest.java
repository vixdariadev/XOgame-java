package com.mygame.tictactoe;

import com.mygame.tictactoe.interfaces.GameRules;
import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.model.GameStatus;
import com.mygame.tictactoe.model.Mark;
import com.mygame.tictactoe.service.RandomComputerPlayer;
import com.mygame.tictactoe.service.StandardGameRules;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameLogicTest {

    private Board board;
    private GameRules rules;

    @BeforeEach
    void setUp() {
        board = new Board();
        rules = new StandardGameRules();
    }

    @Test
    void newBoardShouldBeInProgress() {
        assertEquals(GameStatus.IN_PROGRESS, rules.getStatus(board));
    }

    @Test
    void shouldDetectHorizontalWinForX() {
        board.setMark(1, Mark.X);
        board.setMark(2, Mark.X);
        board.setMark(3, Mark.X);

        assertEquals(GameStatus.X_WON, rules.getStatus(board));
    }

    @Test
    void shouldDetectDiagonalWinForO() {
        board.setMark(1, Mark.O);
        board.setMark(5, Mark.O);
        board.setMark(9, Mark.O);

        assertEquals(GameStatus.O_WON, rules.getStatus(board));
    }

    @Test
    void shouldDetectDrawWhenBoardIsFullWithoutWinner() {
        // X O X
        // X X O
        // O X O
        board.setMark(1, Mark.X);
        board.setMark(2, Mark.O);
        board.setMark(3, Mark.X);
        board.setMark(4, Mark.X);
        board.setMark(5, Mark.X);
        board.setMark(6, Mark.O);
        board.setMark(7, Mark.O);
        board.setMark(8, Mark.X);
        board.setMark(9, Mark.O);

        assertEquals(GameStatus.DRAW, rules.getStatus(board));
    }

    @Test
    void shouldRejectMoveToOccupiedCell() {
        board.setMark(5, Mark.X);

        assertFalse(rules.isValidMove(board, 5));
        assertTrue(rules.isValidMove(board, 1));
    }

    @Test
    void computerShouldChooseOnlyFreeCell() {
        for (int i = 1; i <= 8; i++) {
            board.setMark(i, Mark.X);
        }
        RandomComputerPlayer bot = new RandomComputerPlayer();
        int chosenCell = bot.getMove(board, Mark.O);

        assertEquals(9, chosenCell);
    }
}