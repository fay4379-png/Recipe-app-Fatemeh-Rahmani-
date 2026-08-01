package security;

import database.DatabaseConnection;
import model.User;

import java.sql.*;
import java.util.Scanner;


public class Login {


    public static User login(Scanner scanner) {


        System.out.print("Enter username: ");
        String username = scanner.nextLine().trim();


        System.out.print("Enter password: ");
        String password = scanner.nextLine().trim();



        String sql =
                "SELECT * FROM users WHERE username = ? AND password = ?";



        try (

                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement ps = connection.prepareStatement(sql)

        ) {


            if(connection == null){

                System.out.println("Connection Failed.");
                return null;

            }



            ps.setString(1, username);
            ps.setString(2, password);



            ResultSet rs = ps.executeQuery();



            if(rs.next()){


                int id = rs.getInt("id");

                String name = rs.getString("name");


                User user = new User(
                        id,
                        name,
                        username,
                        password
                );


                System.out.println("Welcome back, " + name);


                return user;


            }
            else{


                System.out.println("Invalid username or password.");

                return null;

            }



        } catch(SQLException e){

            e.printStackTrace();

        }


        return null;

    }

}