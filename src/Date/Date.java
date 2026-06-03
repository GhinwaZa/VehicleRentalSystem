package Date;
import java.time.LocalDate;
import java.util.Scanner;

public class Date {
    private LocalDate date;
    private static Scanner scanner = new Scanner(System.in);

    public Date(LocalDate date, boolean interactive, String dateName) {
        if (interactive) {
            System.out.print("Enter " + dateName + " In Format yyyy-mm-dd (with separators): ");
            String input = scanner.next();

            while (!validateDate(input)) {
                System.out.print("Invalid! Enter " + dateName + " In Format yyyy-mm-dd (with separators): ");
                input = scanner.next();
            }

            int year = Integer.parseInt(input.substring(0,4));
            int month = Integer.parseInt(input.substring(5,7));
            int day = Integer.parseInt(input.substring(8,10));
            this.date = LocalDate.of(year, month, day);
        }
        else {
            this.date = date;
        }
    }

    public boolean isLeapYear(int year) {
        if (year % 400 == 0) return true;
        if (year % 100 == 0) return false;
        return year % 4 == 0;
    }

    public boolean validateDate(String dateString) {

        if (dateString.length() != 10) {
            System.out.println("Invalid format. Use yyyy-mm-dd.");
            return false;
        }

        if (dateString.charAt(4) != '-' || dateString.charAt(7) != '-') {
            System.out.println("Invalid format. Use yyyy-mm-dd.");
            return false;
        }
        int year = Integer.parseInt(dateString.substring(0,4));
        int month = Integer.parseInt(dateString.substring(5,7));
        int day = Integer.parseInt(dateString.substring(8,10));

        if (month < 1 || month >12){
            System.out.println("Invalid Month!");
            return false;
        }

        if (day < 1 || day >31){
            System.out.println("Invalid Day!");
            return false;
        }
        if (month == 2 && day> 28 ){
            if (day>29  || !isLeapYear(year)){
                System.out.println("February has 28 days (29 in leap years).");
                return false;
            }
        }

        if ((month == 4 || month == 6 || month == 9 || month == 11) && day > 30) {
            System.out.println("This month has only 30 days.");
            return false;
        }

        return true;
    }

    public String date() {
        return date.toString();
    }

    public LocalDate getDate() {
        return date;
    }

}


