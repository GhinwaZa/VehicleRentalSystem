package Client;
import java.util.ArrayList;
import java.util.Scanner;
import Person.Person;
import Enterprise.Enterprise;
import Utilities.Utilities;

public abstract class Client {

    protected static Scanner scanner= new Scanner(System.in);

    public int id;
    public String name;
    public String address;
    public String phoneNumber;

    private static String prompt;
    public static String[] clientTypes = {"Person", "Enterprise"};
    private static ArrayList<Client> clients = new ArrayList<Client>();

    public abstract int myType();
    public abstract void printMyInfo();
    public int contractsCount;

    protected Client() {
        System.out.print("Enter Client ID: ");
        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter Client ID: ");
            scanner.next();
        }
        this.id = scanner.nextInt();

        System.out.print("Enter Client Name: ");
        this.name = scanner.next();
        System.out.print("Enter Client Address: ");
        this.address = scanner.next();
        System.out.print("Enter Phone Number: ");
        this.phoneNumber = scanner.next();
    }


    public static void addClient() {
        Utilities.title(prompt, "Select Client Type");
        System.out.println();
        Utilities.listChoices(clientTypes);
        int clientType;

        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter 1 or 2: ");
            scanner.next();
        }
        clientType = scanner.nextInt();
        while (clientType < 1 || clientType > 2) {
            System.out.print("You must enter 1 OR 2 (inclusive): ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter 1 or 2: ");
                scanner.next();
            }
            clientType = scanner.nextInt();
        }

        Client client = null;
        switch (clientType)
        {
            case 1:
                client = new Person();
                break;
            case 2:
                client = new Enterprise();
                break;
            default:
                break;
        }

        clients.add(client);
        System.out.print("A new client was added, type yes to view its info or anything else to go to main menu: ");
        String viewInfo = scanner.next().toLowerCase();
        if (viewInfo.equals("yes")) client.printMyInfo();
    }


    public static Client findClient(int id, boolean interactive) {
        if (interactive) {
            Utilities.title(prompt, "Enter Client ID: ");
            System.out.print("Enter Client ID: ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter Client ID: ");
                scanner.next();
            }
            id = scanner.nextInt();
        }
        for (Client client:clients) {
            if (client.id == id) {
                System.out.println("Client with ID:" + id + " Found");
                client.printMyInfo();
                return client;
            }
        }

        System.out.println("Client with ID:" + id + " Not Found");
        return null;
    }


    public static void viewClients() {
        if (clients.size() > 0) {
            for (Client client:clients) {
                client.printMyInfo();
            }
        } else if (clients.size() == 0) {
            System.out.println("There is no clients currently");
        }
    }


    protected void printInfo() {
        System.out.println("------------------------------------------------------");
        System.out.println("Client Id: " + this.id);
        System.out.println("Name: " + this.name);
        System.out.println("Address: " + this.address);
        System.out.println("Phone Number: " + this.phoneNumber);
    }


    public static void editClient() {
        if (clients.size() == 0) {
            System.out.println("There are no clients currently.");
            return;
        }

        Client client = findClient(0, true);  // interactive = true, asks for ID

        if (client != null) {
            System.out.println("What would you like to edit?");
            String[] options = {"Name", "Address", "Phone Number"};
            Utilities.listChoices(options);
            int choice;
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter 1, 2 or 3: ");
                scanner.next();
            }
            choice = scanner.nextInt();
            scanner.nextLine();  // Clear buffer

            switch (choice) {
                case 1:  // Name
                    System.out.print("Enter new name: ");
                    client.name = scanner.next();
                    break;
                case 2:  // Address
                    System.out.print("Enter new address: ");
                    client.address = scanner.next();
                    break;
                case 3:  // Phone Number
                    System.out.print("Enter new phone number: ");
                    client.phoneNumber = scanner.next();
                    break;
                default:
                    System.out.println("Invalid choice!");
                    return;
            }
            System.out.println("Client information updated successfully!");
            client.printMyInfo();
        }
    }


    public static int clientsCount() {
        return clients.size();
    }


    public boolean vip() {
        if (this.contractsCount >= 5) {
            return true;
        } else {
            return false;
        }
    }


    public static void selectAction(int choice) {
        prompt = Utilities.manageClients[choice - 1];  // ← Changed to manageClients
        switch (choice) {
            case 1:  // Add
                addClient();
                break;
            case 2:  // Find
                findClient(0, true);
                break;
            case 3:  // View All
                viewClients();
                break;
            case 4:  // Edit
                 editClient();
                break;
            default:
                break;
        }
    }
}


