package edu.unl.cse.soft160.group03.burnplan.evaluator;

import java.text.NumberFormat;
import java.util.Scanner;

public class Validator {
    public static boolean validateYesOrNo(String prompt, Scanner scanner) {
        System.out.print(prompt);
        String input = scanner.next();
        while (!input.equalsIgnoreCase("y") && !input.equalsIgnoreCase("yes") &&
                !input.equalsIgnoreCase("n") && !input.equalsIgnoreCase("no")) {
            System.out.println("Invalid input: Input must be either \"Y\" or \"N\"");
            System.out.print(prompt);
            input = scanner.next();
        }
        return input.equalsIgnoreCase("y") || input.equalsIgnoreCase("yes");
    }

    public static double validatePositiveNumber(String prompt, String inputName, Scanner scanner) {
        double number = 0.0;
        boolean isValidInput = false;
        while (!isValidInput) {
            System.out.print(prompt);
            String input = scanner.next();

            try {
                number = Double.parseDouble(input);
                if (number > 0) {
                    isValidInput = true;
                } else {
                    System.out.println("Invalid input: " + inputName + " must be greater than 0.");
                }
            } catch (NumberFormatException numberFormatException) {
                System.out.println("Invalid input: Please enter a valid number.");
            }
        }

        return number;
    }
}
