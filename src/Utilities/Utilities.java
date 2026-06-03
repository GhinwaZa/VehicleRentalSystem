package Utilities;
import java.util.Scanner;

public class Utilities {

    public static String[] mainMenu = {
            "Manage Vehicles",
            "Manage Clients",
            "Manage Contracts",
            "Reports"
    };
    public static String[] manageClients = {"Add A New Client", "Find A Client", "View All Clients", "Edit A Client's Information"};
    public static String[] manageVehicles = {"Add Vehicle", "Delete Vehicle", "Find Vehicle", "View All Vehicles", "View Available Vehicles"};
    public static String[] manageContracts = {
            "Create Contract", "Return Vehicle", "View Finished Contracts", "View Active Contracts", "View Currently Rented Vehicles",
            "View Delayed Vehicles", "View Rentals in Period", "View Clients That Rented A Specific Vehicle",
            "View Person Client Contracts", "View Enterprise Client Contracts", "View Rentals in Period (All)", "View Rentals in Period (Motorcycles)"};
    public static String[] reports = {"Report Company Revenue", "Report VIP Clients", "Report Mostly Rented Vehicles"};


    public static void title(String title, String prompt) {
        System.out.println("=====================================================================");
        System.out.println(title);
        System.out.println("=====================================================================");
        System.out.print(prompt);
    }
    

    public static boolean textToBool(Scanner scanner) {
        String input = scanner.next().toLowerCase();   // ← lowercase immediately

        while (!input.equals("yes") && !input.equals("no")) {
            System.out.print("Enter yes or no: ");
            input = scanner.next().toLowerCase();
        }
        return input.equals("yes");   // simplified return
    }


    public static int boolToInt(boolean bool) {
        if (bool) {
            return 1;
        } else {
            return 0;
        }
    }

    public static void listChoices(String[] choicesArray) {
        for (int i = 0; i < choicesArray.length; i++) {
            System.out.println("\t" + (i + 1) + ")" + choicesArray[i]);
        }
        System.out.print("Your Choice: ");
    }
}



