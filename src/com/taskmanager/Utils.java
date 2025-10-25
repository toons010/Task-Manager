package com.taskmanager;

import java.util.Scanner;

public class Utils {
    public static int safeReadInt(Scanner scanner) {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input.trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid number, try again: ");
            }
        }
    }
}
