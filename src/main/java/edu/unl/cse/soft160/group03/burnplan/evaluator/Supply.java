package edu.unl.cse.soft160.group03.burnplan.evaluator;

import java.util.Scanner;
//Ana Lafrance
public class Supply {
    public static void main(String[] args) {
        // Call the method to gather user input for burn supplies
        gatherUserInput();
    }

    public static void gatherUserInput() {
        Scanner scanner = new Scanner(System.in);

        // Ask if the user has all the necessary supplies
        System.out.println("Do you have all the necessary supplies for the burn? (Y/N)");
        String userInput = scanner.nextLine().toUpperCase();

        if (userInput.equals("Y")) {
            // Ask for the number of acres to be burned
            System.out.println("Enter the number of acres to be burned:");
            int acres = Integer.parseInt(scanner.nextLine());

            // Ask for the number of pumpers
            System.out.println("How many pumpers do you have?");
            int pumpers = Integer.parseInt(scanner.nextLine());

            // Ask for the amount of fire starting fuel
            System.out.println("How many gallons of fire starting fuel do you have?");
            int fuelGallons = Integer.parseInt(scanner.nextLine());

            // Ask for the number of drip torches
            System.out.println("How many drip torches do you have?");
            int dripTorches = Integer.parseInt(scanner.nextLine());

            // Ask for the number of rakes/fire swatters
            System.out.println("How many rakes/fire swatters do you have?");
            int rakes = Integer.parseInt(scanner.nextLine());

            // Ask if the user has a backpack pump
            System.out.println("Do you have at least one backpack pump? (Y/N)");
            String backpackPumpInput = scanner.nextLine().toUpperCase();

            // Ask if the user has a dozer
            System.out.println("Do you have a dozer? (Y/N)");
            String dozerInput = scanner.nextLine().toUpperCase();

            // Output gathered information for confirmation
            System.out.println("\nSummary of Your Supplies:");
            System.out.println("Acres to be burned: " + acres);
            System.out.println("Pumpers available: " + pumpers);
            System.out.println("Fire starting fuel (gallons): " + fuelGallons);
            System.out.println("Drip torches available: " + dripTorches);
            System.out.println("Rakes/fire swatters available: " + rakes);
            System.out.println("Backpack pump available: " + backpackPumpInput);
            System.out.println("Dozer available: " + dozerInput);
        } else {
            System.out.println("The burn cannot be done because you do not have the necessary supplies.");
        }
    }
}
