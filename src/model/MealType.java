package model;

import java.util.Scanner;

public enum MealType {

    BREAKFAST,
    LUNCH,
    DINNER;

    public static MealType chooseMealType(
            Scanner scanner
    ) {

        while (true) {

            System.out.println("Choose meal type:");

            System.out.println("1. Breakfast");
            System.out.println("2. Lunch");
            System.out.println("3. Dinner");


            System.out.print("Choose: ");


            int choice =
                    Integer.parseInt(scanner.nextLine());


            switch (choice) {

                case 1:
                    return BREAKFAST;

                case 2:
                    return LUNCH;

                case 3:
                    return DINNER;

                default:
                    System.out.println("Invaild choise");

            }

        }
    }
    @Override
    public String toString() {

        switch (this) {

            case BREAKFAST:
                return "Breakfast";

            case LUNCH:
                return "Lunch";

            case DINNER:
                return "Dinner";

            default:
                return "";

        }

    }
}
