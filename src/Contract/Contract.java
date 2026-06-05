package Contract;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import Client.Client;
import Person.Person;
import Utilities.Utilities;
import Vehicle.Vehicle;
import Date.Date;
import Enterprise.Enterprise;

public class Contract {

    private static Scanner scanner = new Scanner(System.in);

    private int id;
    private int rentDaysCount;
    private int delayCount;
    private double mainCost;
    private double bill;
    private Date rentDate;
    private Date returnDate;

    private static double[][] vehicleAddedPrices = {{3.0/100, 2.0/100, 5.0/100}, {1.0/100, 2.0/100}, {7.0/100, 10.0/100}}; // Car: "Benzen", "Dezel", "Electricity" / Motor: without side cart, with side cart / Truck: not cooled, cooled
    private static double[] clientDiscountedPrices = {0.0/100, Enterprise.discountAmount}; // Person, Enterprise

    private Client client;
    private Vehicle vehicle;

    private static ArrayList<Contract> contracts = new ArrayList<Contract>();
    private boolean active = true;
    private static String prompt;
    private double finalCost;



    private Contract() {

        int contractsCount = contracts.size();


        System.out.print("Enter Contract ID: ");
        boolean valid = false;
        while (!valid) {
            if (scanner.hasNextInt()) {
                this.id = scanner.nextInt();
                valid = true;
            }
            else{
                String wrongInput = scanner.next();
                System.out.println("That's not a number! You entered: " + wrongInput+". Enter Contract ID: ");
            }
        }

        this.active = true;

        System.out.print("Enter number of rent days: ");

        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter number of rent days: ");
            scanner.next();
        }
        this.rentDaysCount = scanner.nextInt();
        while (this.rentDaysCount < 1) {
            System.out.print("Enter a positive number: ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter a positive number: ");
                scanner.next();
            }
            this.rentDaysCount = scanner.nextInt();
        }

        this.delayCount = 0;

        this.rentDate   = new Date(null, true, "Rent Date");
        this.returnDate = new Date(null, true, "Return Date");

        do {
            // this.vehicle = null;
            do {
                System.out.print("Enter The Vehicle Plate Number: ");
                this.vehicle = Vehicle.findVehicle(scanner.next(), false);
            } while (this.vehicle == null);

            if (!this.vehicle.isAvailable) System.out.println("This vehicle is not available");
        } while (!this.vehicle.isAvailable);

        this.vehicle.rentCount += 1;
        this.vehicle.isAvailable = false;

        do {
            int clientId;
            System.out.print("Enter The ID of the Client: ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter The ID of the Client: ");
                scanner.next();
            }
            clientId = scanner.nextInt();
            this.client = Client.findClient(clientId, false);
        } while (this.client == null);

        int[] vehicleType = this.vehicle.myType();

        double vehicleAddedPrice = this.vehicle.dailyPrice * vehicleAddedPrices[vehicleType[0]][vehicleType[1]];
        double clientDiscountedPrice = this.vehicle.dailyPrice * clientDiscountedPrices[this.client.myType()];

        this.mainCost = (this.vehicle.dailyPrice + vehicleAddedPrice - clientDiscountedPrice) * rentDaysCount;
        // Senior discount (age 60+)
        if (this.client instanceof Person) {
            Person person = (Person) this.client;
            LocalDate birth = LocalDate.parse(person.birthDate);
            LocalDate sixtyYearsAgo = LocalDate.now().minusYears(60);
            if (!birth.isAfter(sixtyYearsAgo)) {   // birth is on or before (today - 60 years)
                this.mainCost *= 0.95;             // 5% discount
            }
        }

        this.bill = 0;
        this.finalCost = this.mainCost;
    }



    public static void addContract() {
        if (Vehicle.vehiclesCount() > 0 && Client.clientsCount() > 0) {
            Utilities.title("Create Contract", "");
            Contract contract = new Contract();
            contracts.add(contract);
            System.out.println("A new contract has been created");
        } else {
            System.out.println("At least one vehicle and client must be created");
        }
    }


    public static void returnVehicle() {
        Utilities.title("Return Vehicle", "Enter vehicle plate number: ");
        String plateNumber = scanner.next();

        for (Contract contract : contracts) {
            if (contract.active && contract.vehicle.plateNumber.equals(plateNumber)) {

                Date actualReturnDate = new Date(null, true, "Actual Return Date");
                LocalDate actualReturn = actualReturnDate.getDate();
                contract.returnDate = actualReturnDate;

                LocalDate expectedReturn = contract.rentDate.getDate().plusDays(contract.rentDaysCount);

                if (actualReturn.isAfter(expectedReturn)) {
                    contract.delayCount = (int) expectedReturn.until(actualReturn).getDays();
                    contract.bill = contract.mainCost * 0.10 * contract.delayCount;
                    contract.finalCost = contract.mainCost + contract.bill;
                }

                System.out.println("------------------------------------------------------");
                System.out.println("INVOICE");
                System.out.println("------------------------------------------------------");
                System.out.println("Daily Rate: " + contract.vehicle.dailyPrice + " SYP x " + contract.rentDaysCount + " days");
                System.out.println("Base Cost: " + (contract.vehicle.dailyPrice * contract.rentDaysCount) + " SYP");
                double surcharges = contract.mainCost - (contract.vehicle.dailyPrice * contract.rentDaysCount);
                System.out.println("Surcharges/Discounts: " + (surcharges >= 0 ? "+" : "") + surcharges + " SYP");
                System.out.println("Main Cost (after adjustments): " + contract.mainCost + " SYP");
                System.out.println("Delay Days: " + contract.delayCount);
                System.out.println("Late Penalty (10%/day): " + contract.bill + " SYP");
                System.out.println("------------------------------------------------------");
                System.out.println("Final Cost: " + contract.finalCost + " SYP");

                contract.vehicle.isAvailable = true;
                contract.active = false;
                contract.client.contractsCount += 1;
                return;
            }
        }
        System.out.println("Vehicle not found or already returned");
    }



    // View The Contracts In Company (Required in two states: the contracts are active, finished)
    public static void viewContracts(boolean active) {
        boolean found = false;
        for (Contract contract:contracts) {
            if (contract.active == active) {
                System.out.println("------------------------------------------------------");
                System.out.println("Client Name Type and Name: " + Client.clientTypes[contract.client.myType()] + ", " + contract.client.name);
                System.out.println("Vehicle Type: " + Vehicle.vehicleTypes[contract.vehicle.myType()[0]]);
                System.out.println("Vehicle Brand and Model: " + contract.vehicle.brand + ", " + contract.vehicle.model);
                System.out.println("Rent Date: " + contract.rentDate.date());
                if (contract.active) {
                    System.out.println("Expected Return: " + contract.returnDate.date());
                } else {
                    System.out.println("Actual Return: " + contract.returnDate.date());
                }
                 found = true;
            }
        }
        if (!found) {
            if (active) {
                System.out.println("No active contracts found.");
            } else {
                System.out.println("No finished contracts found.");
            }
        }
    }


    // View Contracts For A Specific Client (Required in two states: per client name, the client is enterprise)
    public static void viewContractsPerClient(String clientName) {
        boolean found = false;
        if (clientName.isEmpty()) { // Enterprise clients
            for (Contract contract : contracts) {
                if (contract.client.myType() == 1) {
                    printContractDetails(contract);
                    found = true;
                }
            }
        } else {
            for (Contract contract : contracts) {
                if (contract.client.name.equalsIgnoreCase(clientName)) {
                    printContractDetails(contract);
                    found = true;
                }
            }
        }
        if (!found) {
            System.out.println("No contracts found for this client.");
        }
    }



    // View the vehicle that are currently rented
    public static void viewCurrentlyRentedVehicles() {
        boolean found = false;
        for (Contract contract:contracts) {
            if (!contract.vehicle.isAvailable) {
                contract.vehicle.printMyInfo();
                found = true;
            }
        }
        if (!found){
            System.out.println("No Currently Rented Vehicles");
        }
    }


    // View the vehicle that have bill
    public static void viewBilledVehicles() {
        boolean found = false;
        for (Contract contract:contracts) {
            // I put [contract.vehicle.available == false] because if that was true that means the vehicle is returned an its bill have been paid
            if (contract.bill > 0.0 && !contract.vehicle.isAvailable) {
                contract.vehicle.printMyInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles with unpaid penalties.");
        }
    }


    // View vehicle that rented for specific period (Required in two states: All Vehicles, Only Motors)
    public static void viewRentedVehicles(boolean onlyMotors, Date rentDate, Date returnDate) {
        boolean found = false;
        for (Contract contract:contracts) {
            LocalDate contractRent = contract.rentDate.getDate();
            LocalDate contractReturn = contract.returnDate.getDate();
            LocalDate searchStart = rentDate.getDate();
            LocalDate searchEnd = returnDate.getDate();

            // Check if contract falls within the search period
            if (!contractRent.isBefore(searchStart) && !contractReturn.isAfter(searchEnd)) {
                if (onlyMotors) {
                    if (contract.vehicle.myType()[0] == 1) {
                        contract.vehicle.printMyInfo();
                        found = true;
                    }
                }
                else {
                    contract.vehicle.printMyInfo();
                    found = true;
                }
            }
        }

        if (!found) {
            System.out.println("Vehicles Not Found");
        }
    }


    // View clients that rented a specific vehicle
    public static void viewRentedClients(String plateNumber) {
        boolean found = false;
        for (Contract contract : contracts) {
            if (contract.vehicle.plateNumber.equals(plateNumber)) {
                contract.client.printMyInfo();
                found = true;
            }
        }
        if (!found) {
            System.out.println("No clients have rented this vehicle.");
        }
    }


    public static double reportCompanyRevenue() {
        double revenue = 0;
        for (Contract contract:contracts) {
            if (!contract.active) {
                revenue += contract.finalCost;
            }
        }
        return revenue;
    }


    public static void reportVipClients() {
        ArrayList<Integer> printedIds = new ArrayList<>();
        boolean found = false;

        for (Contract contract:contracts) {
            if (contract.client.vip() && !printedIds.contains(contract.client.id)) {
                contract.client.printMyInfo();
                printedIds.add(contract.client.id);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No VIP clients found.");
        }
    }




    public static void reportMostlyRentedVehicles() {
        ArrayList<String> printedPlates = new ArrayList<>();

        // Find the highest rent count
        int maxRent = 0;
        for (Contract contract : contracts) {
            if (contract.vehicle.rentCount > maxRent) {
                maxRent = contract.vehicle.rentCount;
            }
        }

        // Print vehicles with that count
        boolean found = false;
        for (Contract contract : contracts) {
            if (contract.vehicle.rentCount == maxRent && !printedPlates.contains(contract.vehicle.plateNumber)) {
                contract.vehicle.printMyInfo();
                printedPlates.add(contract.vehicle.plateNumber);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rented vehicles found.");
        }
    }


    private static void printContractDetails(Contract c) {
        System.out.println("------------------------------------------------------");
        System.out.println("Contract ID: " + c.id);
        System.out.println("Client: " + c.client.name);
        System.out.println("Vehicle: " + c.vehicle.brand + " " + c.vehicle.model +
                " (" + c.vehicle.plateNumber + ")");
        System.out.println("Rent Date: " + c.rentDate.date());
        System.out.println("Expected Return: " + c.returnDate.date());
        System.out.println("Status: " + (c.active ? "Active" : "Ended"));
        System.out.println("Main Cost: " + c.mainCost + " SYP");
        if (!c.active) {
            System.out.println("Final Cost: " + c.finalCost + " SYP");
        }
    }


    public static void selectAction(int choice) {
        prompt = Utilities.manageContracts[choice - 1];
        switch (choice) {
            case 1:  // Create Contract
                addContract();
                break;
            case 2:  // Return Vehicle
                returnVehicle();
                break;
            case 3:  // View Finished Contracts
                viewContracts(false);
                break;
            case 4:  // View Active Contracts
                viewContracts(true);
                break;
            case 5:  // View Currently Rented Vehicles
                viewCurrentlyRentedVehicles();
                break;
            case 6:  // View Delayed Vehicles
                viewBilledVehicles();
                break;
            case 7:  // View Rentals in Period
                viewRentedVehicles(false, new Date(null, true, "Start Date"), new Date(null, true, "End Date"));
                break;
            case 8:  // View Clients That Rented A Specific Vehicle
                System.out.print("Enter Vehicle Plate Number: ");
                viewRentedClients(scanner.next());
                break;
            case 9:  // View Person Client Contracts
                System.out.print("Enter Client Name: ");
                viewContractsPerClient(scanner.next());
                break;
            case 10: // View Enterprise Client Contracts
                viewContractsPerClient("");
                break;
            case 11: // View Rentals in Period (All)
                viewRentedVehicles(false, new Date(null, true, "Start Date"), new Date(null, true, "End Date"));
                break;
            case 12: // View Rentals in Period (Motorcycles)
                viewRentedVehicles(true, new Date(null, true, "Start Date"), new Date(null, true, "End Date"));
                break;
            default:
                break;
        }
    }
}

