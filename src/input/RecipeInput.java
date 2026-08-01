package input;

import model.Category;
import model.Ingredient;
import model.Recipe;
import model.Unit;

import java.util.Scanner;

public class RecipeInput {

    public static Recipe createRecipe(Scanner scanner) {

        String foodName;

        while (true) {

            System.out.print("Enter food name: ");

            foodName = scanner.nextLine().trim();

            if (foodName.isEmpty()) {

                System.out.println("Food name cannot be empty.");

            } else {

                break;

            }

        }

        int servings;

        while (true) {

            System.out.print("Enter number of servings: ");

            try {

                servings = Integer.parseInt(scanner.nextLine());

                if (servings > 0) {

                    break;

                }else {

                    System.out.println("Number of servings must be greater than zero.");

                }
            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

            }

        }

        int prepTime;

        while (true) {

            System.out.print("Enter preparation time (minutes): ");

            try {

                prepTime = Integer.parseInt(scanner.nextLine());

                if (prepTime > 0) {

                    break;

                }

                System.out.println("Preparation time must be greater than zero.");

            } catch (NumberFormatException e) {

                System.out.println("Please enter a valid number.");

            }

        }

        Category category = Category.chooseCategory(scanner);

        String instructions;

        while (true) {

            System.out.println("Enter instructions (type END when finished):");

            StringBuilder builder = new StringBuilder();

            while (true) {

                String line = scanner.nextLine();

                if (line.equalsIgnoreCase("END")) {

                    break;

                }

                builder.append(line).append("\n");

            }


            instructions = builder.toString().trim();


            if (instructions.isEmpty()) {

                System.out.println("Instructions cannot be empty.");

            } else {

                break;

            }

        }

        Recipe recipe = new Recipe(
                foodName,
                servings,
                prepTime,
                category,
                instructions
        );

        while (true) {

            System.out.print("Enter ingredient name (or type stop): ");

            String ingredientName = scanner.nextLine().trim();

            if (ingredientName.equalsIgnoreCase("stop")) {

                break;

            }

            if (ingredientName.isEmpty()) {

                System.out.println("model.Ingredient name cannot be empty.");

                continue;

            }
            boolean exists = false;

            for(Ingredient existingIngredient: recipe.getIngredients()){

                if(existingIngredient.getNameOfMaterial().equalsIgnoreCase(ingredientName)){

                    exists = true;
                    break;

                }

            }

            if(exists){

                System.out.println("Ingredient already exists in this recipe.");

                continue;

            }

            double amount;

            while (true) {

                System.out.print("Enter amount: ");

                try {

                    amount = Double.parseDouble(scanner.nextLine());

                    if (amount > 0) {

                        break;

                    }

                    System.out.println("Amount must be greater than zero.");

                } catch (NumberFormatException e) {

                    System.out.println("Please enter a valid number.");

                }

            }

            Unit unit = Unit.chooseUnit(scanner);
            if(unit == null){

                System.out.println("Ingredient cancelled.");

                continue;

            }

            Ingredient ingredient = new Ingredient(
                    ingredientName,
                    amount,
                    unit
            );

            recipe.addIngredient(ingredient);
            System.out.println(ingredient + " added successfully.");

        }

        return recipe;

    }

}