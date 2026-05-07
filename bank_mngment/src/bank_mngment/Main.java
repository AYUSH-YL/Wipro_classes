package bank_mngment;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            System.out.println("\nMy Bank");
            System.out.println("1. User Creation");
            System.out.println("2. Account Info");
            System.out.println("3. Transaction");
            System.out.println("4. Transaction History");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");
            
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> UserService.registerUser(sc);
                case 2 -> AccountService.showAccountInfo(sc);
                case 3 -> TransactionService.manageTransaction(sc);
                case 4 -> TotalTransaction.showHistory(sc);
                case 5 -> {
                    System.out.println("Thank you");
                    return;
                }
                default -> System.out.println("Invalid option try again.");
            }
        }
    }
}