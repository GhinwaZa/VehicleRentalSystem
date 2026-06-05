package Truck;
import Utilities.Utilities;
import Vehicle.Vehicle;

public class Truck extends Vehicle {
    public int loadCapacity;
    public boolean cooled;
    // Scanner is inherited from parent (Vehicle class)

    public Truck() {
        super();
        System.out.print("Enter Load Capacity (in kilograms): ");
        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter Load Capacity: ");
            scanner.next();
        }
        this.loadCapacity = scanner.nextInt();
        while (this.loadCapacity <= 0) {
            System.out.print("You must enter a number larger than 0: ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter a positive number: ");
                scanner.next();
            }
            this.loadCapacity = scanner.nextInt();
        }
        System.out.print("Do you want cooling/refrigeration? (yes/no): ");
        this.cooled = Utilities.textToBool(scanner);
    }

    @Override
    public double calculateRentalCost(int days) {
        double cost = this.dailyPrice * days;
        if (this.cooled) {
            cost *= 1.05;
        }
        return cost;
    }


    public int[] myType() {
        int[] type = {2, Utilities.boolToInt(cooled)};
        return type;
    }

    public void printMyInfo() {
        this.printInfo();
        System.out.println("Load Capacity: " + this.loadCapacity);
        if (this.cooled) {
            System.out.println("Cooled: Yes");
        } else {
            System.out.println("Cooled: No");
        }

    }
}


