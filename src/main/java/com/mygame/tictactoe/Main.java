package com.mygame.tictactoe;

import com.mygame.tictactoe.interfaces.GameDisplay;
import com.mygame.tictactoe.interfaces.GameInput;
import com.mygame.tictactoe.interfaces.GameRules;
import com.mygame.tictactoe.interfaces.Player;
import com.mygame.tictactoe.model.Board;
import com.mygame.tictactoe.service.ConsoleGameDisplay;
import com.mygame.tictactoe.service.ConsoleGameInput;
import com.mygame.tictactoe.service.HumanPlayer;
import com.mygame.tictactoe.service.RandomComputerPlayer;
import com.mygame.tictactoe.service.StandardGameRules;

import java.util.Scanner; // додала для зчитування вибору режиму в консолі

public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        GameRules rules = new StandardGameRules();
        GameInput input = new ConsoleGameInput();
        GameDisplay display = new ConsoleGameDisplay();

        // --- Початок моїх змін: вибір режиму гри ---
        Scanner scanner = new Scanner(System.in);
        Player player1; // раніше тут одразу створювався HumanPlayer
        Player player2 = new RandomComputerPlayer();

        while (true) {
            System.out.println("Оберіть режим гри:");
            System.out.println("1 - Людина проти Комп'ютера");
            System.out.println("2 - Комп'ютер проти Комп'ютера");
            System.out.print("Ваш вибір (1 або 2): ");

            String choice = scanner.nextLine().trim();
            if ("1".equals(choice)) {
                player1 = new HumanPlayer(input);
                System.out.println("Обрано режим: Людина проти Комп'ютера.\n");
                break;
            } else if ("2".equals(choice)) {
                // підставляю другого комп'ютера замість людини (працює через інтерфейс Player)
                player1 = new RandomComputerPlayer();
                System.out.println("Обрано режим: Комп'ютер проти Комп'ютера.\n");
                break;
            } else {
                System.out.println("Некоректний вибір! Введіть 1 або 2.\n");
            }
        }
        // --- Кінець моїх змін ---

        GameController controller = new GameController(
                player1, // передаю обраного першого гравця, сам GameController не змінювала
                player2,
                rules,
                display,
                input,
                board
        );

        controller.playGame();
    }
}