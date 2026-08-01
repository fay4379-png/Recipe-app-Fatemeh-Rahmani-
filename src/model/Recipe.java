package model;

import java.util.ArrayList;

public class Recipe {

    private String foodName;
    private int numberOfServings;
    private int prepTime;
    private Category category;
    private String instructions;
    private ArrayList<Ingredient> ingredients;

    public Recipe(String foodName,
                  int numberOfServings,
                  int prepTime,
                  Category category,
                  String instructions) {

        setFoodName(foodName);
        setNumberOfServings(numberOfServings);
        setPrepTime(prepTime);
        setCategory(category);
        setInstructions(instructions);

        ingredients = new ArrayList<>();
    }

//**Getters

    public String getFoodName() {
        return foodName;
    }

    public int getNumberOfServings() {
        return numberOfServings;
    }

    public int getPrepTime() {
        return prepTime;
    }

    public Category getCategory() {
        return category;
    }

    public String getInstructions() {
        return instructions;
    }

    public ArrayList<Ingredient> getIngredients() {
        return ingredients;
    }

//**Setters

    public void setFoodName(String foodName) {

        if (foodName == null || foodName.trim().isEmpty()) {
            throw new IllegalArgumentException("Food name cannot be empty.");
        }

        this.foodName = foodName.trim();

    }

    public void setNumberOfServings(int numberOfServings) {

        if (numberOfServings <= 0) {
            throw new IllegalArgumentException("Number of servings must be greater than zero.");
        }

        this.numberOfServings = numberOfServings;

    }

    public void setPrepTime(int prepTime) {

        if (prepTime <= 0) {
            throw new IllegalArgumentException("Prep time must be greater than zero.");
        }

        this.prepTime = prepTime;

    }

    public void setCategory(Category category) {

        if (category == null) {
            throw new IllegalArgumentException("model.Category cannot be null.");
        }

        this.category = category;

    }

    public void setInstructions(String instructions) {

        if (instructions == null || instructions.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructions cannot be empty.");
        }

        this.instructions = instructions.trim();

    }



    public void addIngredient(Ingredient newIngredient) {

        if (newIngredient == null) {
            throw new IllegalArgumentException("Ingredient cannot be null.");
        }


        for (Ingredient existingIngredient : ingredients) {

            if (existingIngredient.getNameOfMaterial().equalsIgnoreCase(newIngredient.getNameOfMaterial())) {

                System.out.println("model.Ingredient already exists in this recipe.");
                return;

            }
        }


        ingredients.add(newIngredient);

    }



    public void showRecipe() {

        System.out.println("Food Name : " + foodName);
        System.out.println("Servings : " + numberOfServings);
        System.out.println("Prep Time : " + prepTime + " minutes");
        System.out.println("model.Category : " + category);
        System.out.println("Instructions : " + instructions);

        System.out.println("Ingredients:");

        if (ingredients.isEmpty()) {

            System.out.println("No ingredients.");

        } else {

            for (Ingredient ingredient : ingredients) {

                System.out.println("- " + ingredient);

            }

        }

    }

}