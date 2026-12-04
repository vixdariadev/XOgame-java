package com.mygame.tictactoe.service;

import com.mygame.tictactoe.interfaces.GameInput;
import com.mygame.tictactoe.model.Mark;

import java.util.Scanner;

public class ConsoleGameInput implements GameInput {
    private final Scanner scanner;

    public ConsoleGameInput() {
        this.scanner = new Scanner(System.in);
    }

    @Override
    public Mark readMark() {
        while (true) {
            System.out.print("Оберіть символ (X або O): ");
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("X") || input.equals("Х")) { // враховано і латинську X, і кириличну Х
                return Mark.X;
            }
            if (input.equals("O") || input.equals("О") || input.equals("0")) {
                return Mark.O;
            }
            System.out.println("Помилка! Введіть X або O.");
        }
    }

    @Override
    public int readCell() {
        while (true) {
            System.out.print("Введіть номер вільної клітинки (1-9): ");
            String input = scanner.nextLine().trim();
            try {
                int cell = Integer.parseInt(input);
                if (cell >= 1 && cell <= 9) {
                    return cell;
                }
                System.out.println("Помилка! Число має бути від 1 до 9.");
            } catch (NumberFormatException e) {
                System.out.println("Помилка! Потрібно ввести ціле число від 1 до 9.");
            }
        }
    }
}