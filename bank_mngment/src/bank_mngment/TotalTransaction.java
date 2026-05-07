package bank_mngment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class TotalTransaction {

    public static void showHistory(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) {
            System.out.print("Enter Username: ");
            String username = sc.nextLine();
            System.out.print("Enter Password: ");
            String password = sc.nextLine();
            String authSql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement psAuth = con.prepareStatement(authSql);
            psAuth.setString(1, username);
            psAuth.setString(2, password);
            ResultSet rsAuth = psAuth.executeQuery();

            if (rsAuth.next()) {
                String sql = "SELECT transaction_id, type, amount, trans_date FROM total_transactions WHERE username = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setString(1, username);
                ResultSet rs = ps.executeQuery();
                System.out.println("\nTransaction History");
                System.out.println("ID\tType\t\tAmount\tDate");
                
                while (rs.next()) {
                    String tid = rs.getString(1);
                    String type = rs.getString(2);
                    double amt = rs.getDouble(3);
                    String date = rs.getString(4);
                    
                    System.out.println(tid + "\t" + type + "\t\t" + amt + "\t" + date);
                }
            } else {
                System.out.println("Invalid username or password.");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}