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
}
