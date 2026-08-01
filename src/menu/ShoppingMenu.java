package menu;

import dao.ShoppingListDAO;
import model.User;

import java.util.Scanner;


public class ShoppingMenu {


    public static void show(
            Scanner scanner,
            User user
    ){


        while(true){


            System.out.println("\n====== SHOPPING LIST ======");

            System.out.println("1. Generate Shopping List");

            System.out.println("2. Show Shopping List");

            System.out.println("3. Mark Item As Bought");

            System.out.println("4. Delete Item");

            System.out.println("5. Back");



            int choice =
                    Integer.parseInt(scanner.nextLine());



            switch(choice) {

                case 1:{
                    System.out.print(
                            "Enter week date (yyyy-mm-dd): "
                    );

                    String weekDate =
                            scanner.nextLine();


                    ShoppingListDAO.generateShoppingList(
                            user.getId(),
                            weekDate
                    );

                    break;}


                case 2:{

                    System.out.print(
                            "Enter week date (yyyy-mm-dd): "
                    );


                    String weekDate =
                            scanner.nextLine();


                    ShoppingListDAO.showShoppingList(
                            user.getId(),
                            weekDate
                    );


                    break;}

                case 3:{
                    System.out.print(
                            "Enter week date (yyyy-mm-dd): "
                    );


                    String weekDate =
                            scanner.nextLine();


                    ShoppingListDAO.showShoppingList(
                            user.getId(),
                            weekDate
                    );


                    System.out.print(
                            "Enter shopping item id: "
                    );


                    int shoppingItemId =
                            Integer.parseInt(scanner.nextLine());


                    ShoppingListDAO.markAsBought(
                            shoppingItemId
                    );

                    break;}

                case 4: {

                    System.out.print(
                            "Enter week date (yyyy-mm-dd): "
                    );


                    String weekDate =
                            scanner.nextLine();



                    ShoppingListDAO.showShoppingList(
                            user.getId(),
                            weekDate
                    );


                    System.out.print(
                            "Enter shopping item id: "
                    );

                    int shoppingItemId =
                            Integer.parseInt(scanner.nextLine());

                    ShoppingListDAO.deleteItem(
                            shoppingItemId
                    );

                    break;

                }
                case 5:{
                    return;}



                default:{
                    System.out.println(
                            "Invalid choice."
                    );}
            }
        }
        }
}