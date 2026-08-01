package menu;

import dao.MealPlanDAO;
import dao.RecipeDAO;
import model.DayOfWeek;
import model.MealPlan;
import model.MealType;
import model.User;

import java.util.Scanner;

// Handles all meal planner menu interactions.
// Gets user input and calls MealPlanDAO methods to manage meal plans

public class MealPlanMenu {


    private static boolean isValidDate(String date){

        return date.matches("\\d{4}-\\d{2}-\\d{2}");

    }


    public static void show(
            Scanner scanner,
            User user
    ) {


        while (true) {


            System.out.println("\n====== MEAL PLANNER ======");

            System.out.println("1. Add Meal");
            System.out.println("2. View Weekly Plan");
            System.out.println("3. Update Meal");
            System.out.println("4. Delete Meal");
            System.out.println("5. Copy Week");
            System.out.println("6. Back");


            System.out.print("Choose: ");


            int choice =
                    Integer.parseInt(scanner.nextLine());



            switch (choice) {

                case 1:
                    RecipeDAO.showAllRecipes();
                    System.out.print("Choose recipe id: ");

                    int recipeId =
                            Integer.parseInt(scanner.nextLine());

                    if(!RecipeDAO.recipeExists(recipeId)){

                        System.out.println(
                                "Recipe not found."
                        );

                        break;

                    }



                    System.out.print("Enter day name: ");

                    DayOfWeek day = DayOfWeek.chooseDay(scanner);


                    System.out.print("Enter meal type (Breakfast/Lunch/Dinner): ");

                    MealType mealType = MealType.chooseMealType(scanner);



                    System.out.print("Enter week start date (yyyy-mm-dd): ");

                    String date =
                            scanner.nextLine();


                    if(!isValidDate(date)){

                        System.out.println(
                                "Invalid date format."
                        );

                        break;

                    }



                    MealPlan mealPlan =
                            new MealPlan(
                                    user.getId(),
                                    recipeId,
                                    day,
                                    mealType,
                                    date
                            );



                    MealPlanDAO.addMealPlan(mealPlan);
                    break;


                case 2:


                    MealPlanDAO.showUserMealPlans(
                            user.getId()
                    );
                    break;


                case 3:
                    MealPlanDAO.showUserMealPlans(
                            user.getId()
                    );


                    System.out.print(
                            "Enter meal plan id to update: "
                    );


                    int updateId =
                            Integer.parseInt(scanner.nextLine());



                    RecipeDAO.showAllRecipes();


                    System.out.print(
                            "Choose new recipe id: "
                    );


                    int newRecipeId =
                            Integer.parseInt(scanner.nextLine());

                    if(!RecipeDAO.recipeExists(newRecipeId)){

                        System.out.println(
                                "Recipe not found."
                        );

                        break;

                    }
                    DayOfWeek newDay =
                            DayOfWeek.chooseDay(scanner);


                    MealType newMealType =
                            MealType.chooseMealType(scanner);



                    MealPlanDAO.updateMealPlan(
                            updateId,
                            user.getId(),
                            newRecipeId,
                            newDay,
                            newMealType
                    );


                    break;



                case 4:
                    MealPlanDAO.showUserMealPlans(
                            user.getId()
                    );

                    System.out.print(
                            "Enter meal plan id to delete: "
                    );

                    int deleteId =
                            Integer.parseInt(scanner.nextLine());



                    MealPlanDAO.deleteMealPlan(
                            deleteId,
                            user.getId()
                    );
                    break;


                case 5:
                    System.out.print("Enter old week date (yyyy-mm-dd): ");

                    String oldWeek =
                            scanner.nextLine();

                    if(!isValidDate(oldWeek)){

                        System.out.println(
                                "Invalid date format."
                        );

                        break;

                    }



                    System.out.print("Enter new week date (yyyy-mm-dd): ");

                    String newWeek =
                            scanner.nextLine();

                    if(!isValidDate(newWeek)){

                        System.out.println(
                                "Invalid date format."
                        );

                        break;

                    }

                    MealPlanDAO.copyWeek(
                            user.getId(),
                            oldWeek,
                            newWeek
                    );


                    break;



                case 6:
                    return;


                default:
                    System.out.println("Invalid choice.");

            }
        }
    }
}