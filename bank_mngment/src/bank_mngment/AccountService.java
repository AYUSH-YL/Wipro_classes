package bank_mngment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class AccountService {

    public static void showAccountInfo(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) { 

            System.out.println("\nAccount Authentication");
            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            System.out.print("Enter Password: ");
            String password = sc.nextLine();
            
            String sql = "SELECT userid, username, balance, phoneno FROM users WHERE username = ? AND password = ?";
            
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("\nAccount Details");
                System.out.println("User ID    : " + rs.getInt("userid"));
                System.out.println("Name       : " + rs.getString("username"));
                System.out.printf("Balance    : Rs%.2f\n", rs.getDouble("balance"));
                System.out.println("Phone No   : " + rs.getString("phoneno"));
                System.out.println();
            } else {
                System.out.println("Invalid username or password. Access denied.");
            }

        } catch (Exception e) {
        	System.out.println(e);
        }
    }
}