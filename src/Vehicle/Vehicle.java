package Vehicle;

import java.util.ArrayList;
import java.util.Scanner;
import Utilities.Utilities;
import Car.Car;
import Motor.Motor;
import Truck.Truck;

//إضافة مركبة، حذف مركبة، البحث عن مركبة برقم اللوحة، عرض جميع المركبات ، عرض جميع المركبات المتاحة

public abstract class Vehicle {

    protected static Scanner scanner = new Scanner(System.in);

    public String plateNumber;
    public String brand;
    public String model;
    public int dailyPrice;
    public boolean isAvailable       = true;

    private static ArrayList<Vehicle> vehicles = new ArrayList<Vehicle>();
    public static String[] vehicleTypes = {"Car", "Motor", "Truck"};

    public abstract void printMyInfo();
    public abstract int[] myType();
    private static String prompt;
    public int rentCount = 0;
    public abstract double calculateRentalCost(int days);

    protected Vehicle() {

        System.out.print("Enter Vehicle Brand: ");
        this.brand = scanner.next();
        System.out.print("Enter Vehicle Model: ");
        this.model = scanner.next();
        System.out.print("Enter Vehicle Daily Price in SYP: ");

        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter Vehicle Daily Price in SYP: ");
            scanner.next();
        }
        this.dailyPrice = scanner.nextInt();
        while (this.dailyPrice <= 0) {
            System.out.print("Enter a positive number: ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter a positive number: ");
                scanner.next();
            }
            this.dailyPrice = scanner.nextInt();
        }

        System.out.print("Enter the Plate Number: ");
        this.plateNumber = scanner.next();

    }


    public static void addVehicle() {
        Utilities.title(prompt, "Select Vehicle Type\n");
        Utilities.listChoices(vehicleTypes);

        int vehicleType;
        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Please enter 1, 2 or 3: ");
            scanner.next();
        }
        vehicleType = scanner.nextInt();
        while (vehicleType < 1 || vehicleType > 3) {
            System.out.print("You must enter a number between 1 to 3 (inclusive): ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Please enter 1, 2 or 3: ");
                scanner.next();
            }
            vehicleType = scanner.nextInt();
        }
        Vehicle vehicle = null;

        switch (vehicleType)
        {
            case 1:
                vehicle = new Car();
                break;
            case 2:
                vehicle = new Motor();
                break;
            case 3:
                vehicle = new Truck();
                break;
            default:
                break;
        }

        vehicles.add(vehicle);
        System.out.print("A new vehicle was added, type yes to view its info or anything else to go to main menu: ");
        String viewInfo = scanner.next().toLowerCase();
        if (viewInfo.equals("yes")) vehicle.printMyInfo();
    }


    public static void deleteVehicle() {
        Utilities.title(prompt, "Enter Vehicle plateNumber: ");
        String plateNumber = scanner.next();
        for (int i = 0, vehiclesLength = vehicles.size(); i < vehiclesLength; i++) {
            if (vehicles.get(i).plateNumber.equalsIgnoreCase(plateNumber)) {
                vehicles.remove(i);
                System.out.println("Deleted Vehicle with Plate Number: " + plateNumber );
                return;
            }
        }
        System.out.println("Vehicle with Plate Number:" + plateNumber + " Not Found");
    }


    public static Vehicle findVehicle(String plateNumber, boolean interactive) {
        if (interactive) {
            Utilities.title(prompt, "Enter Vehicle Plate Number: ");
            System.out.print("Enter Vehicle Plate Number: ");
            plateNumber = scanner.next();
        }
        for (Vehicle vehicle:vehicles) {
            if (vehicle.plateNumber.equals(plateNumber)) {
                System.out.println("Vehicle with plateNumber:" + plateNumber + " Found");
                vehicle.printMyInfo();
                return vehicle;
            }
        }
        System.out.println("Vehicle with plateNumber:" + plateNumber + " Not Found");
        return null;
    }


    public static void viewAllVehicles() {
        if (vehicles.size() > 0) {
            for (Vehicle vehicle:vehicles) {
                vehicle.printMyInfo();
            }
        } else if (vehicles.size() == 0) {
            System.out.println("There are no Vehicles currently");
        }
    }


    public static void viewAvailableVehicles() {
        int count = 0;
        for (Vehicle vehicle:vehicles) {
            if (vehicle.isAvailable) {
                vehicle.printMyInfo();
                count++;
            }
        }
        if (count == 0) {
            System.out.println("There is no available vehicles currently");
        }
    }


    protected void printInfo() {
        System.out.println("------------------------------------------------------");
        System.out.println("Vehicle plateNumber: " + this.plateNumber);
        System.out.println("Brand: " + this.brand);
        System.out.println("Model: " + this.model);
        System.out.println("Daily Price: " + this.dailyPrice + "SYP");
        if (this.isAvailable) {
            System.out.println("Available: Yes");
        } else {
            System.out.println("Available: No");
        }
    }


    public static int vehiclesCount() {
        return vehicles.size();
    }

    public static void selectAction(int choice) {
        prompt = Utilities.manageVehicles[choice - 1];
        switch (choice) {
            case 1:
                addVehicle();
                break;
            case 2:
                deleteVehicle();
                break;
            case 3:
                findVehicle("", true);
                break;
            case 4:
                viewAllVehicles();
                break;
            case 5:
                viewAvailableVehicles();
                break;
            default:
                break;
        }
    }
}



