package bank_mngment;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UserService {

    public static void registerUser(Scanner sc) {
        try (Connection con = DBConnection.getConnection()) {

            System.out.println("User Registration");
            System.out.print("Enter Username: ");
            String username = sc.nextLine();
            System.out.print("Enter Password: ");
            String password = sc.nextLine();
            System.out.print("Remember the username and password for login.\n");
            System.out.print("Enter Address: ");
            String address = sc.nextLine();
            System.out.print("Enter Phone Number: ");
            String phone = sc.nextLine();
            String sql = "INSERT INTO users (username, password, address, phoneno, balance) VALUES (?, ?, ?, ?, 0.0)";           
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, address);
            ps.setString(4, phone);
            int result = ps.executeUpdate();

            if (result > 0) {
                System.out.println("User registered");
            }

        } catch (Exception e) {
            if (e.getMessage().contains("Duplicate entry")) {
                System.out.println("Error: That username is already taken.");
            } else {
                e.printStackTrace();
            }
        }
    }
}