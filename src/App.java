import Utilities.Utilities;
import Vehicle.Vehicle;
import Client.Client;
import Contract.Contract;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int choice;

        do {
            Utilities.title("Main Menu", "");
            System.out.println("\t0) Exit The Program");
            Utilities.listChoices(Utilities.mainMenu);
            choice = scanner.nextInt();

            switch (choice) {
                case 0:
                    System.out.println("GoodBye!");
                    break;

                case 1: // Manage Vehicles
                    do {
                        Utilities.title("Manage Vehicles", "");
                        System.out.println("\t0) Back");
                        Utilities.listChoices(Utilities.manageVehicles);
                        int vehicleChoice = scanner.nextInt();
                        if (vehicleChoice == 0) break;
                        Vehicle.selectAction(vehicleChoice);
                    } while (true);
                    break;

                case 2: // Manage Clients
                    do {
                        Utilities.title("Manage Clients", "");
                        System.out.println("\t0) Back");
                        Utilities.listChoices(Utilities.manageClients);
                        int clientChoice = scanner.nextInt();
                        if (clientChoice == 0) break;
                        Client.selectAction(clientChoice);
                    } while (true);
                    break;

                case 3: // Manage Contracts
                    do {
                        Utilities.title("Manage Contracts", "");
                        System.out.println("\t0) Back");
                        Utilities.listChoices(Utilities.manageContracts);
                        int contractChoice = scanner.nextInt();
                        if (contractChoice == 0) break;
                        Contract.selectAction(contractChoice);
                    } while (true);
                    break;

                case 4: // Reports
                    do {
                        Utilities.title("Reports", "");
                        System.out.println("\t0) Back");
                        Utilities.listChoices(Utilities.reports);
                        int reportChoice = scanner.nextInt();
                        if (reportChoice == 0) break;
                        switch (reportChoice) {
                            case 1:
                                System.out.println("Total Revenue: " + Contract.reportCompanyRevenue() + " SYP");
                                break;
                            case 2:
                                Contract.reportVipClients();
                                break;
                            case 3:
                                Contract.reportMostlyRentedVehicles();
                                break;
                            default:
                                System.out.println("Invalid choice!");
                        }
                    } while (true);
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 0);
        scanner.close();
    }
}


