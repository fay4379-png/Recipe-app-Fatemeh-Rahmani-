package menu;

import model.User;

import java.util.Scanner;


public class MainMenu {


    public static void show(
            Scanner scanner,
            User user
    ){

        while(true){

            System.out.println("\n====== MAIN MENU ======");

            System.out.println("Welcome " + user.getName());

            System.out.println("1. Recipe Management");
            System.out.println("2. Meal Planner");
            System.out.println("3. Shopping List");
            System.out.println("4. Logout");


            System.out.print("Choose: ");


            int choice =
                    Integer.parseInt(scanner.nextLine());


            switch(choice){

                case 1:

                    RecipeMenu.show(scanner,user);

                    break;


                case 2:

                    MealPlanMenu.show(scanner,user);

                    break;


                case 3:

                    ShoppingMenu.show(scanner,user);

                    break;


                case 4:

                    return;


                default:

                    System.out.println("Invalid choice.");

            }

        }

    }

}