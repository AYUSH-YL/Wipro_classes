package bank_mngment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class TransactionService {

    public static void manageTransaction(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) { 
            System.out.println("\n Transaction Portal");
            System.out.print("Enter Username: ");
            String username = sc.nextLine();
            System.out.print("Enter Password: ");
            String password = sc.nextLine();
            
            String authSql = "SELECT balance FROM users WHERE username = ? AND password = ?";
            PreparedStatement psAuth = con.prepareStatement(authSql);
            psAuth.setString(1, username);
            psAuth.setString(2, password);
            ResultSet rs = psAuth.executeQuery();

            if (rs.next()) {
                double currentBalance = rs.getDouble("balance");
                System.out.println("Authentication Successful. Current Balance: Rs." + currentBalance);

                System.out.println("\n1. Deposit");
                System.out.println("2. Withdraw");
                System.out.println("3. Send Money");
                System.out.print("Choose action: ");
                int action = sc.nextInt();

                if (action == 1) {
                    System.out.print("Enter Deposit Amount: ");
                    double amount = sc.nextDouble();
                    if (amount > 0) {
                        updateBalance(con, username, currentBalance + amount);
                        logTransaction(con, username, "Deposit", amount);
                        System.out.println("Successfully deposited " + amount);
                    }

                } else if (action == 2) {
                    System.out.print("Enter Withdrawal Amount: ");
                    double amount = sc.nextDouble();
                    if (amount > 0 && amount <= currentBalance) {
                        updateBalance(con, username, currentBalance - amount);
                        logTransaction(con, username, "Withdrawal", amount);
                        System.out.println("Successfully withdrew " + amount);
                    }

                } else if (action == 3) {
                    sc.nextLine();
                    System.out.print("Enter Recipient Username: ");
                    String recipient = sc.nextLine();
                    System.out.print("Enter Amount to Send: ");
                    double amount = sc.nextDouble();

                    if (amount > 0 && amount <= currentBalance) {
                        updateBalance(con, username, currentBalance - amount);
                        updateBalance(con, recipient, getBalance(con, recipient) + amount);
                        
                        logTransaction(con, username, "Sent", amount);
                        logTransaction(con, recipient, "Received", amount);
                        System.out.println("Successfully sent " + amount + " to " + recipient);
                    }
                }
            } else {
                System.out.println("Authentication failed.");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }

    private static void updateBalance(Connection con, String user, double bal) throws Exception {
        String sql = "UPDATE users SET balance = ? WHERE username = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setDouble(1, bal);
        ps.setString(2, user);
        ps.executeUpdate();
    }

    private static double getBalance(Connection con, String user) throws Exception {
        String sql = "SELECT balance FROM users WHERE username = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, user);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) return rs.getDouble("balance");
        return 0;
    }

    private static void logTransaction(Connection con, String user, String type, double amt) throws Exception {
        String countSql = "SELECT COUNT(*) FROM total_transactions WHERE username = ?";
        PreparedStatement psCount = con.prepareStatement(countSql);
        psCount.setString(1, user);
        ResultSet rs = psCount.executeQuery();
        rs.next();
        int nextNum = rs.getInt(1) + 1;
        
        String tId = user + nextNum;

        String sql = "INSERT INTO total_transactions (transaction_id, username, type, amount) VALUES (?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, tId);
        ps.setString(2, user);
        ps.setString(3, type);
        ps.setDouble(4, amt);
        ps.executeUpdate();
    }
}