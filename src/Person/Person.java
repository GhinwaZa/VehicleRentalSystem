package Person;
import Client.Client;

public class Person extends Client {
    public int driveLicense = 0;
    public String birthDate;

    public Person() {
        super();
        System.out.print("Enter Driver License Number: ");
        while (!scanner.hasNextInt()) {
            System.out.print("That's not a number. Enter Driver License Number: ");
            scanner.next();
        }
        this.driveLicense = scanner.nextInt();
        while (this.driveLicense <= 0) {
            System.out.print("Enter a positive number: ");
            while (!scanner.hasNextInt()) {
                System.out.print("That's not a number. Enter a positive number: ");
                scanner.next();
            }
            this.driveLicense = scanner.nextInt();
        }

        System.out.print("Enter The Birth Date (yyyy-mm-dd): ");
        this.birthDate = scanner.next();
    }

    public int myType() {
        return 0;
    }
    public void printMyInfo() {
        this.printInfo();
        System.out.println("Driver License: " + this.driveLicense);
        System.out.println("Birth Date: " + this.birthDate);
    }
}

