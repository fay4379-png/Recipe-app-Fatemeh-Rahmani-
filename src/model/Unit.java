package model;

import java.util.Scanner;

public enum Unit {

    GRAM,
    KILOGRAM,
    LITER,
    PIECE;


    public static Unit chooseUnit(Scanner scanner) {

        while (true) {

            System.out.println("\nChoose model.Unit");

            System.out.println("1. Gram");
            System.out.println("2. Kilogram");
            System.out.println("3. Liter");
            System.out.println("4. Piece");
            System.out.println("0. Cancel");


            System.out.print("Enter your choice: ");

            String choice = scanner.nextLine().trim();


            switch (choice) {


                case "1":
                    return GRAM;


                case "2":
                    return KILOGRAM;


                case "3":
                    return LITER;


                case "4":
                    return PIECE;


                case "0":

                    return null;


                default:

                    System.out.println("The entered number is not valid, my friend!");

            }

        }

    }



    @Override
    public String toString() {

        switch(this) {

            case GRAM:
                return "Gram";

            case KILOGRAM:
                return "Kilogram";

            case LITER:
                return "Liter";

            case PIECE:
                return "Piece";

            default:
                return "";

        }

    }

}