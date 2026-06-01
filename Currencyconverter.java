import java.util.Scanner;

public class Currencyconverter {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double amount, convertedAmount;
        int choice;

        System.out.println("Currency Converter");
        System.out.println("1. INR to USD");
        System.out.println("2. USD to INR");
        System.out.print("Choose option: ");
        choice = sc.nextInt();

        System.out.print("Enter amount: ");
        amount = sc.nextDouble();

        if (choice == 1) {
            convertedAmount = amount / 96.0;  // 1 USD = 96 INR
            System.out.println("Converted Amount = $" + convertedAmount);
        }
        else if (choice == 2) {
            convertedAmount = amount * 96.0;
            System.out.println("Converted Amount = ₹" + convertedAmount);
        }
        else {
            System.out.println("Invalid Choice");
        }

        sc.close();
    }
}
