package edu.unl.cse.soft160.group03.burnplan.evaluator;

import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;

public class BurnPlanEvaluationApp {

    public static int getDateInput(Scanner scanner, String parse) {
        int result = 0;
        if (parse.equals("month")) {
            do {
                System.out.print("Please enter the month of the burn date (1-12): ");
                String input = scanner.nextLine();
                try {
                    result = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter the month as an integer number. \"" + input + "\" is not an integer number");
                }
            } while (result < 1 || result > 12);
        } else if (parse.equals("day")) {
            System.out.print("Please enter the day of the burn (1-31): ");
            result = scanner.nextInt();
        } else if (parse.equals("year")) {
            System.out.print("Please enter the year of the burn date: ");
            result = scanner.nextInt();
        } else {
            System.err.println("An error occurred and a method (getDateInput) was used improperly");
            System.exit(1);
        }
        return result;
    }


    public Date getUserDate(Scanner scanner) {
        int year = getDateInput(scanner, "year");
        int month = getDateInput(scanner, "month");
        int day = getDateInput(scanner, "day");
        Date burnDate = new Calendar.Builder().setDate(year, month - 1, day).setTimeOfDay(0, 0, 0).build().getTime();
        Date today = Calendar.getInstance().getTime();
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DATE, 2);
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
        //main app file
    }
}
