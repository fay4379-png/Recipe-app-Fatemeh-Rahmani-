package main;

import menu.MainMenu;
import model.User;
import security.Register;
import security.Login;

import java.util.Scanner;


public class Main {


    public static void main(String[] args) {


        Scanner scanner = new Scanner(System.in);


        while(true){

            System.out.println("\n====== RECIPE APP ======");

            System.out.println("1. Register");

            System.out.println("2. Login");

            System.out.println("3. Exit");


            System.out.print("Choose: ");



            int choice =
                    Integer.parseInt(scanner.nextLine());



            switch(choice){

                case 1:
                    Register.register(scanner);

                    break;

                case 2:
                    User user =
                            Login.login(scanner);


                    if(user != null){


                        MainMenu.show(scanner,user);


                    }
                    break;


                case 3:
                    System.out.println(
                            "Goodbye!"
                    );


                    scanner.close();

                    return;

                default:


                    System.out.println(
                            "Invalid choice."
                    );
            }
        }
    }
}