package edu.unl.cse.soft160.group03.burnplan.evaluator;

import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import edu.unl.cse.soft160.json_connections.connection.RestConnection;

import java.io.IOException;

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
//                scanner.close();
            }
        }
    }

    public static int getDateInput(Scanner scanner, String parse) {
        int result = 0;
        switch (parse) {
            case "month":
                do {
                    System.out.print("Please enter the month of the burn date (1-12): ");
                    String input = scanner.next();
                    try {
                        result = Integer.parseInt(input);
                    } catch (NumberFormatException e) {
                        System.out.println("Please enter the month as an integer number. \"" + input + "\" is not an integer number");
                    }
                } while (result < 1 || result > 12);
                break;
            case "day":
                System.out.print("Please enter the day of the burn (1-31): ");
                result = scanner.nextInt();
                break;
            case "year":
                System.out.print("Please enter the year of the burn date: ");
                result = scanner.nextInt();
                break;
            default:
                System.err.println("An error occurred and a method (getDateInput) was used improperly");
                System.exit(1);
        }
        return result;
    }


    public static Date getUserDate(Scanner scanner) {
        int year = getDateInput(scanner, "year");
        int month = getDateInput(scanner, "month");
        int day = getDateInput(scanner, "day");
        Date burnDate = new Calendar.Builder().setDate(year, month - 1, day).setTimeOfDay(0, 0, 0).build().getTime();
        Date today = Calendar.getInstance().getTime();
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 1);
        calendar.set(Calendar.HOUR, 0);
        calendar.set(Calendar.MINUTE, 0);
        calendar.set(Calendar.SECOND, 0);
        Date startWindow = calendar.getTime();

        calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 6);
        calendar.set(Calendar.HOUR, 23);
        calendar.set(Calendar.MINUTE, 59);
        calendar.set(Calendar.SECOND, 59);
        Date endWindow = calendar.getTime();

        if (burnDate.before(today)) {
            System.out.println("Burn date must be after today.");
            burnDate = getUserDate(scanner);
        } else if (burnDate.before(startWindow) || burnDate.after(endWindow)) {
            System.out.println("Burn date must be between 2 and 5 days in the future.");
            burnDate = getUserDate(scanner);
        }
        return burnDate;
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

        Date burnDate = getUserDate(scanner);
    }
}
