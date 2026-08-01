package model;

import java.util.Scanner;

public enum Category {

    BREAKFAST,
    LUNCH,
    DINNER,
    DESSERT,
    DRINK;


    public static Category chooseCategory(Scanner scanner){

        while(true){

            System.out.println("\nChoose model.Category");

            System.out.println("1. Breakfast");
            System.out.println("2. Lunch");
            System.out.println("3. Dinner");
            System.out.println("4. Dessert");
            System.out.println("5. Drink");

            System.out.print("Enter your choice as a number: ");


            try {

                int choice = Integer.parseInt(scanner.nextLine());


                switch(choice){

                    case 1:
                        return BREAKFAST;

                    case 2:
                        return LUNCH;

                    case 3:
                        return DINNER;

                    case 4:
                        return DESSERT;

                    case 5:
                        return DRINK;

                    default:
                        System.out.println("Wrong Choice!");

                }


            } catch(NumberFormatException e){

                System.out.println("Please enter a number.");

            }

        }

    }

}