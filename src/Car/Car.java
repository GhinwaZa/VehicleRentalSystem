package Car;

import Vehicle.Vehicle;

import Utilities.Utilities;

public class Car extends Vehicle {
    private int fuelType;
    public boolean ac;
    public int chairCount;
    public static String[] fuelTypes = {"Benzen", "Dezel", "Electricity"};
    // Scanner is inherited from parent (Vehicle class)

    public Car() {
        super();
        System.out.println("Enter The Number Of Fuel Type");
        Utilities.listChoices(fuelTypes);

        int fuelTypeInput;
        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter 1, 2 or 3: ");
            scanner.next();
        }
        fuelTypeInput = scanner.nextInt() - 1;
        while (fuelTypeInput < 0 || fuelTypeInput > 2) {
            System.out.print("You must enter a number between 1 to 3 (inclusive): ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter 1, 2 or 3: ");
                scanner.next();
            }
            fuelTypeInput = scanner.nextInt() - 1;
        }
        this.fuelType = fuelTypeInput;

        System.out.print("Do you want air conditioning? (yes/no): ");
        this.ac = Utilities.textToBool(scanner);

        System.out.print("Enter Chair Count (must be >= 2 and <= 12): ");
        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter Chair Count: ");
            scanner.next();
        }
        this.chairCount = scanner.nextInt();
        while (this.chairCount < 2 || this.chairCount > 12) {
            System.out.print("You must enter Chair Count between 2 and 12 (inclusive): ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter Chair Count: ");
                scanner.next();
            }
            this.chairCount = scanner.nextInt();
        }
    }

    @Override
    public double calculateRentalCost(int days) {
        double cost = this.dailyPrice * days;

        // EV surcharge +5%
        if (this.fuelType == 2) {  // Electricity
            cost *= 1.05;
        }

        // Luxury brand surcharge +10%
        if (this.brand.equalsIgnoreCase("BMW") ||
                this.brand.equalsIgnoreCase("Mercedes") ||
                this.brand.equalsIgnoreCase("Audi") ||
                this.brand.equalsIgnoreCase("Lexus")) {
            cost *= 1.10;
        }

        return cost;
    }


    public int[] myType() {
        int[] type = {0, this.fuelType};
        return type;
    }

    public void printMyInfo() {

        this.printInfo();
        System.out.println("Fuel Type: " + fuelTypes[this.fuelType]);
        if (this.ac == true) {
            System.out.println("Air Conditioning: Yes");
        } else {
            System.out.println("Air Conditioning: No");
        }
        System.out.println("Chair Count: " + this.chairCount);

    }

}


