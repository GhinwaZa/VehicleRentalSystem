package Enterprise;
import Client.Client;

public class Enterprise extends Client {
    public int commercialRecord;
    public static double discountAmount = 10.0 / 100;

    public Enterprise() {
        super();

        System.out.print("Enter Commercial Record: ");
        this.commercialRecord = scanner.nextInt();
        while (this.commercialRecord <= 0) {
            System.out.print("Enter a positive number: ");
            this.commercialRecord = scanner.nextInt();
        }


    }


    public int myType () {

        return 1;
    }

    public void printMyInfo () {
        this.printInfo();
        System.out.println("Commercial Record: " + this.commercialRecord);
        if (discountAmount > 0) {
            System.out.println("Discount Amount: " + (discountAmount * 100) + "%");
        } else {
            System.out.println("Discount Amount: No Discount");
        }
    }


}

