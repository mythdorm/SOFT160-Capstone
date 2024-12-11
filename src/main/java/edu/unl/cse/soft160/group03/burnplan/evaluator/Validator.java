package edu.unl.cse.soft160.group03.burnplan.evaluator;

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

    public static double validateNumberGreaterThanOrEqualToValue(String prompt, String inputName, Scanner scanner, double value) {
        double number = 0.0;
        boolean isValidInput = false;
        while (!isValidInput) {
            System.out.print(prompt);
            String input = scanner.next();

            try {
                number = Double.parseDouble(input);
                if (number >= value) {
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

    public static double validateInBetweenRange(String prompt, String inputName, Scanner scanner, double minimumValue, double maximumValue) {
        double number = 0.0;
        boolean isValidInput = false;
        while (!isValidInput) {
            System.out.print(prompt);
            String input = scanner.next();

            try {
                number = Double.parseDouble(input);
                if (number >= minimumValue && number <= maximumValue) {
                    isValidInput = true;
                } else {
                    System.out.println("Invalid input: " + inputName + " must be between " + minimumValue + " and " + maximumValue + " (inclusive)");
                }
            } catch (NumberFormatException numberFormatException) {
                System.out.println("Invalid input: Please enter a valid number.");
            }
        }

        return number;
    }

    public static int validateIntegerInBetweenRange(String prompt, String inputName, Scanner scanner, int minimumValue, int maximumValue) {
        int number = 0;
        boolean isValidInput = false;
        while (!isValidInput) {
            System.out.print(prompt);
            String input = scanner.next();

            try {
                number = Integer.parseInt(input);
                if (number >= minimumValue && number <= maximumValue) {
                    isValidInput = true;
                } else {
                    System.out.println("Invalid input: " + inputName + " must be between " + minimumValue + " and " + maximumValue + " (inclusive)");
                }
            } catch (NumberFormatException numberFormatException) {
                System.out.println("Invalid input: Please enter a valid number.");
            }
        }

        return number;
    }
}
