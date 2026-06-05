package Motor;
import Utilities.Utilities;
import Vehicle.Vehicle;

public class Motor extends Vehicle {
    public int engineCapacity;
    public boolean hasSideCar;
    // Scanner is inherited from parent (Vehicle class)

    public Motor() {
        super();
        System.out.print("Enter Engine Capacity: ");
        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter Engine Capacity: ");
            scanner.next();
        }
        this.engineCapacity = scanner.nextInt();
        while (this.engineCapacity <= 0) {
            System.out.print("You must enter a number larger than 0: ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter a positive number: ");
                scanner.next();
            }
            this.engineCapacity = scanner.nextInt();
        }

        System.out.print("Do you want a side car? (yes/no)");
        this.hasSideCar = Utilities.textToBool(scanner);
    }

    @Override
    public double calculateRentalCost(int days) {
        double cost = this.dailyPrice * days;

        // Sidecar surcharge +2%
        if (this.hasSideCar) {
            cost *= 1.02;
        }

        return cost;
    }


    public int[] myType() {
        int[] type = {1, Utilities.boolToInt(hasSideCar)};
        return type;
    }

    public void printMyInfo() {
        
        this.printInfo();
        System.out.println("Engine Capacity: " + this.engineCapacity);
        if (this.hasSideCar) {
            System.out.println("Has Side Car: Yes");
        } else {
            System.out.println("Has Side Car: No");
        }
        
    }
}

