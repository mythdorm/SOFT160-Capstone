package edu.unl.cse.soft160.group03.burnplan.evaluator;

import edu.unl.cse.soft160.json_connections.connection.RestConnection;

import java.io.IOException;
import java.util.Scanner;

import static edu.unl.cse.soft160.group03.burnplan.evaluator.BurnPlanEvaluationApp.FireTypeSelector.getUserFireType;

public class BurnPlanEvaluationApp {
    public static class FireTypeSelector {

        // Enum for fire types
        public enum FireType {
            HEADFIRE, BACKFIRE, BLACKLINE
        }

        public static FireType getUserFireType(Scanner scanner) {
            System.out.println("Select the type of fire by entering a number:");
            System.out.println("1 - HEADFIRE");
            System.out.println("2 - BACKFIRE");
            System.out.println("3 - BLACKLINE");

            try {
                int choice = scanner.nextInt();
                switch (choice) {
                    case 1:
                        return FireType.HEADFIRE;
                    case 2:
                        return FireType.BACKFIRE;
                    case 3:
                        return FireType.BLACKLINE;
                    default:
                        System.out.println("Invalid input. Please enter 1, 2, or 3.");
                        return null;
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a valid number.");
                return null;
            } finally {
                scanner.close();
            }
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        FireTypeSelector.FireType selectedFireType = getUserFireType(scanner);

        if (selectedFireType != null) {
            System.out.println("You selected: " + selectedFireType);
        } else {
            System.out.println("Number is invalid.");
        }

        String apiKey = null;
        try {
            apiKey = RestConnection.getApiKey("openweathermap");
        } catch (IOException ioException) {
            System.out.println("Unable to get API key");
            System.exit(1);
        }
<<<<<<< HEAD
=======


>>>>>>> a9052829880326a935933dfaf2aa608b835477d9
    }
}
