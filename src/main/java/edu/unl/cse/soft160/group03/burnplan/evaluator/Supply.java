import edu.unl.cse.soft160.group03.burnplan.evaluator.EquipmentName;

import java.util.Scanner;

public class getUserSupply {

    private EquipmentName itemName;
    private double requiredQuantityPerUnit;
    private double quantityAvailable;

    // Constructor to initialize the supply item with the EquipmentName enum
    public getUserSupply(EquipmentName itemName, double requiredQuantityPerUnit) {
        this.itemName = itemName;
        this.requiredQuantityPerUnit = requiredQuantityPerUnit;
    }

    // Method to check if the supply meets the requirement
    public boolean isSufficient(double acresToBurn) {
        double requiredQuantity = acresToBurn / requiredQuantityPerUnit;
        return quantityAvailable >= requiredQuantity;
    }

    // Main method to interact with the user and verify input
    public static void main(String[] args) {
        // Create a scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Define supplies and their required quantity per unit
        getUserSupply pumper = new getUserSupply(EquipmentName.PUMPER, 80);  // 1 pumper per 80 acres
        getUserSupply fireFuel = new getUserSupply(EquipmentName.FUEL, 10);  // 10 gallons of fuel per 100 acres
        getUserSupply dripTorch = new getUserSupply(EquipmentName.DRIP_TORCH, 100);  // 1 drip torch per 100 acres
        getUserSupply rake = new getUserSupply(EquipmentName.RAKE, 50);  // 1 rake per 50 acres
        getUserSupply backpackPump = new getUserSupply(EquipmentName.BACKPACK_PUMP, 20);  // 1 backpack pump per 20 acres
        getUserSupply dozer = new getUserSupply(EquipmentName.DOZER, 80);  // 1 dozer per 80 acres

        // Ask the user for the acres to be burned
        System.out.print("Enter the number of acres to be burned: ");
        double acresToBurn = scanner.nextDouble();

        // Verify supplies for each item
        verifySupply(pumper, scanner, acresToBurn, EquipmentName.PUMPER);
        verifySupply(fireFuel, scanner, acresToBurn, EquipmentName.FUEL);
        verifySupply(dripTorch, scanner, acresToBurn, EquipmentName.DRIP_TORCH);
        verifySupply(rake, scanner, acresToBurn, EquipmentName.RAKE);
        verifySupply(backpackPump, scanner, acresToBurn, EquipmentName.BACKPACK_PUMP);
        verifySupply(dozer, scanner, acresToBurn, EquipmentName.DOZER);

        // Close the scanner
        scanner.close();
    }

    // Method to ask the user about the supply and verify if it's sufficient
    private static void verifySupply(getUserSupply supply, Scanner scanner, double acresToBurn, EquipmentName equipmentName) {
        // Ask the user if they have the supply
        System.out.print("Do you have " + equipmentName.toString().toLowerCase().replace("_", " ") + "? (yes/no): ");
        String response = scanner.next().toLowerCase();

        // If they have the supply, ask how many units they have
        if (response.equals("yes")) {
            System.out.print("How many " + equipmentName.toString().toLowerCase().replace("_", " ") + "(s) do you have? ");
            supply.quantityAvailable = scanner.nextDouble();

            // Check if the available supply is enough
            if (supply.isSufficient(acresToBurn)) {
                System.out.println(equipmentName.toString().toLowerCase().replace("_", " ") + " is sufficient for " + acresToBurn + " acres.");
            } else {
                System.out.println(equipmentName.toString().toLowerCase().replace("_", " ") + " is NOT sufficient for " + acresToBurn + " acres.");
            }
        } else {
            System.out.println("You do not have the necessary " + equipmentName.toString().toLowerCase().replace("_", " ") + " for " + acresToBurn + " acres.");
        }
    }
}
