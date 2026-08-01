package security;

import database.DatabaseConnection;
import model.User;

import java.sql.*;
import java.util.Scanner;

public class Register {

    public static boolean usernameExists(String username) {

        String sql = "SELECT * FROM users WHERE username = ?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setString(1, username);

            ResultSet rs = ps.executeQuery();

            return rs.next();

        } catch (SQLException e) {

            e.printStackTrace();
            return false;

        }

    }

    public static void saveUser(User user) {

        String sql = "INSERT INTO users(name,username,password) VALUES(?,?,?)";

        try (
                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setString(1, user.getName());
            ps.setString(2, user.getUsername());
            ps.setString(3, user.getPassword());

            ps.executeUpdate();

            System.out.println("model.User registered successfully!");

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }

    public static void register(Scanner scanner) {

        while (true) {

            System.out.print("Enter your name (or stop): ");

            String name = scanner.nextLine().trim();

            if (name.equalsIgnoreCase("stop"))
                break;



            String username;

            while (true) {

                System.out.print("Enter username: ");

                username = scanner.nextLine().trim();

                if (username.isEmpty()) {

                    System.out.println("Username cannot be empty!");
                    continue;

                }


                if (usernameExists(username)) {

                    System.out.println("Username already exists!");

                } else {

                    break;

                }

            }

            String password;

            while (true) {

                System.out.print("Enter password: ");

                password = scanner.nextLine().trim();

                if (password.isEmpty()) {

                    System.out.println("Password cannot be empty!");

                }  else {

                    break;

                }

            }

            User user = new User(name, username, password);

            saveUser(user);

        }

    }

}