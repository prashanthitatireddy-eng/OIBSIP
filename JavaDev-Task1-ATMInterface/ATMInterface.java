import java.util.Scanner;

public class ATMInterface {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double balance = 1000;
        int choice;

        System.out.println("Welcome Prashanthi - ATM Interface");

        while (true) {
            System.out.println("\n1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose option: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("Your Balance is: " + balance);
            } 
            else if (choice == 2) {
                System.out.print("Enter Deposit Amount: ");
                double deposit = sc.nextDouble();
                balance = balance + deposit;
                System.out.println("Deposit Successful! New Balance: " + balance);
            } 
            else if (choice == 3) {
                System.out.print("Enter Withdraw Amount: ");
                double withdraw = sc.nextDouble();
                if (withdraw <= balance) {
                    balance = balance - withdraw;
                    System.out.println("Withdraw Successful! New Balance: " + balance);
                } else {
                    System.out.println("Insufficient Balance!");
                }
            } 
            else if (choice == 4) {
                System.out.println("Thank you! Visit Again Prashanthi");
                break;
            } 
            else {
                System.out.println("Invalid Option! Try Again");
            }
        }
        sc.close();
    }
}
