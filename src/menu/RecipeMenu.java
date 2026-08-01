package menu;

import dao.RecipeDAO;
import model.Category;
import model.Recipe;
import model.User;
import input.RecipeInput;

import java.util.Scanner;

public class RecipeMenu {

    public static void show(
            Scanner scanner,
            User user
    ) {

        while (true) {

            System.out.println("\n====== RECIPE MENU ======");

            System.out.println("1. Add Recipe");
            System.out.println("2. View My Recipes");
            System.out.println("3. Update Recipe");
            System.out.println("4. Delete Recipe");
            System.out.println("5. Search Recipe");
            System.out.println("6. Statistics");
            System.out.println("7. Back");

            System.out.print("Choose: ");

            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    Recipe recipe = RecipeInput.createRecipe(scanner);

                    RecipeDAO.saveCompleteRecipe(
                            recipe,
                            user.getId()
                    );

                    break;

                case 2:

                    RecipeDAO.showMyRecipes(user.getId());

                    break;

                case 3:

                    RecipeDAO.showMyRecipes(user.getId());

                    System.out.print("\nEnter Recipe ID: ");

                    int updateId =
                            Integer.parseInt(scanner.nextLine());

                    System.out.println("\nEnter new recipe information:");

                    Recipe updatedRecipe =
                            RecipeInput.createRecipe(scanner);

                    RecipeDAO.updateRecipe(
                            updateId,
                            user.getId(),
                            updatedRecipe
                    );

                    break;

                case 4:

                    RecipeDAO.showMyRecipes(user.getId());

                    System.out.print("\nEnter Recipe ID: ");

                    int deleteId =
                            Integer.parseInt(scanner.nextLine());

                    RecipeDAO.deleteRecipe(
                            deleteId,
                            user.getId()
                    );

                    break;

                case 5:

                    searchMenu(scanner);

                    break;

                case 6:

                    RecipeDAO.showRecipeStatistics(user.getId());

                    RecipeDAO.showFavoriteCategory(user.getId());

                    RecipeDAO.showRecipesPerCategory(user.getId());

                    break;

                case 7:

                    return;

                default:

                    System.out.println("Invalid choice.");

            }

        }

    }

    private static void searchMenu(Scanner scanner) {

        while (true) {

            System.out.println("\n====== SEARCH ======");

            System.out.println("1. Search By Name");
            System.out.println("2. Search By Category");
            System.out.println("3. Search By Ingredient");
            System.out.println("4. Back");

            System.out.print("Choose: ");

            int choice =
                    Integer.parseInt(scanner.nextLine());

            switch (choice) {

                case 1:

                    System.out.print("Enter recipe name: ");

                    RecipeDAO.searchByName(
                            scanner.nextLine().trim()
                    );

                    break;

                case 2:

                    Category category =
                            Category.chooseCategory(scanner);

                    if(category == null){

                        continue;

                    }

                    RecipeDAO.searchByCategory(
                            category.toString()
                    );

                case 3:

                    System.out.print("Enter ingredient name: ");

                    RecipeDAO.searchByIngredient(
                            scanner.nextLine().trim()
                    );

                    break;

                case 4:

                    return;

                default:

                    System.out.println("Invalid choice.");

            }

        }

    }

}