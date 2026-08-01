package model;

import java.util.Scanner;

public enum DayOfWeek {

    MONDAY,
    TUESDAY,
    WEDNESDAY,
    THURSDAY,
    FRIDAY,
    SATURDAY,
    SUNDAY;

    public static DayOfWeek chooseDay(Scanner scanner) {

        while (true) {

            System.out.println("Choose day:");

            System.out.println("1. Monday");
            System.out.println("2. Tuesday");
            System.out.println("3. Wednesday");
            System.out.println("4. Thursday");
            System.out.println("5. Friday");
            System.out.println("6. Saturday");
            System.out.println("7. Sunday");

            System.out.print("Choose: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:
                    return MONDAY;

                case 2:
                    return TUESDAY;

                case 3:
                    return WEDNESDAY;

                case 4:
                    return THURSDAY;

                case 5:
                    return FRIDAY;

                case 6:
                    return SATURDAY;

                case 7:
                    return SUNDAY;

                default:
                    System.out.println("The entered day is invalid.");
            }
        }
    }
    @Override
    public String toString() {

        switch (this) {

            case MONDAY:
                return "Monday";

            case TUESDAY:
                return "Tuesday";

            case WEDNESDAY:
                return "Wednesday";

            case THURSDAY:
                return "Thursday";

            case FRIDAY:
                return "Friday";

            case SATURDAY:
                return "Saturday";

            case SUNDAY:
                return "Sunday";

            default:
                return "";

        }

    }
}
