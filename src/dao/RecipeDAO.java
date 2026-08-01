package dao;

import model.Ingredient;
import model.Recipe;
import database.DatabaseConnection;

import java.sql.*;

public class RecipeDAO {


  // Checks if a recipe with the given name already exists.
// Used before saving a new recipe to prevent duplicate recipes.
    public static boolean recipeExists(String foodName){

        String sql =
                "SELECT id FROM recipes WHERE food_name= ?";


        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ){

            ps.setString(1, foodName);

            ResultSet rs = ps.executeQuery();

            return rs.next();


        }catch(SQLException e){

            e.printStackTrace();

        }


        return false;
    }

    // Checks if a recipe exists by its ID.
// Used when working with an existing recipe.
    public static boolean recipeExists(int recipeId){


        String sql =
                "SELECT id FROM recipes WHERE id=?";


        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ){


            ps.setInt(1, recipeId);


            ResultSet rs =
                    ps.executeQuery();


            return rs.next();


        }catch(SQLException e){

            e.printStackTrace();

        }


        return false;

    }

    public static int saveRecipe(Recipe recipe, int userId) {


        if(recipeExists(recipe.getFoodName())){

            System.out.println("model.Recipe already exists!");
            return -1;

        }



        String sql =
                "INSERT INTO recipes(food_name, number_of_servings, prep_time, category, instructions, user_id)" +
                        " VALUES(?,?,?,?,?,?)";



        try(

                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(
                                sql,
                                Statement.RETURN_GENERATED_KEYS
                        )

        ){


            ps.setString(1, recipe.getFoodName());

            ps.setInt(2, recipe.getNumberOfServings());

            ps.setInt(3, recipe.getPrepTime());

            ps.setString(4, recipe.getCategory().toString());

            ps.setString(5, recipe.getInstructions());

            ps.setInt(6, userId);


            ps.executeUpdate();


            ResultSet rs = ps.getGeneratedKeys();



            if(rs.next()){

                return rs.getInt(1);

            }



        }catch(SQLException e){

            e.printStackTrace();

        }


        return -1;

    }


    // Checks whether an ingredient already exists.
// Returns its ID if found.
    public static int ingredientExists(String ingredientName) {

            String sql = "SELECT id FROM ingredients WHERE ingredient_name = ?";

            try (
                    Connection connection = DatabaseConnection.getConnection();

                    PreparedStatement ps = connection.prepareStatement(sql);
            ) {

                if (connection == null) {
                    System.out.println("Connection Failed.");
                    return -1;
                }


                ps.setString(1, ingredientName);

                ResultSet rs = ps.executeQuery();

                if (rs.next()) {

                    return rs.getInt("id");

                }


            } catch (SQLException e) {

                e.printStackTrace();

            }

            return -1;

        }


    // Saves a new ingredient into the database.
// Returns the generated ingredient ID.
    public static int saveIngredient(Ingredient ingredient) {

        String sql = "INSERT INTO ingredients (ingredient_name) VALUES (?)";
        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(
                        sql,
                        Statement.RETURN_GENERATED_KEYS
                )
        ) {

            if (connection == null) {
                System.out.println("Connection Failed.");
                return -1;
            }

            ps.setString(1, ingredient.getNameOfMaterial());

            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();

            if (rs.next()) {

                return rs.getInt(1);

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return -1;

    }


    // Gets an existing ingredient ID or creates a new one.
    public static int getOrCreateIngredientId(Ingredient ingredient) {

        int ingredientId = ingredientExists(ingredient.getNameOfMaterial());

        if (ingredientId != -1) {

            return ingredientId;

        }

        return saveIngredient(ingredient);

    }


    // Checks if an ingredient is already linked to a recipe.
    public static boolean recipeIngredientExists(
            int recipeId,
            int ingredientId
    ){

        String sql =
                "SELECT * FROM recipe_ingredients WHERE recipe_id=? AND ingredient_id=?";


        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ){

            ps.setInt(1, recipeId);
            ps.setInt(2, ingredientId);


            ResultSet rs = ps.executeQuery();


            return rs.next();


        }catch(SQLException e){

            e.printStackTrace();

        }


        return false;
    }

    public static String getIngredientUnit(
            int recipeId,
            int ingredientId
    ) {

        String sql =
                "SELECT unit FROM recipe_ingredients WHERE recipe_id=? AND ingredient_id=?";

        try (

                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ) {

            ps.setInt(1, recipeId);
            ps.setInt(2, ingredientId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                return rs.getString("unit");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

        return null;

    }


    // Saves the relationship between a recipe and an ingredient.
// Also stores the ingredient amount and unit.
    public static void saveRecipeIngredient(
            int recipeId,
            int ingredientId,
            Ingredient ingredient
    ){


        if(recipeIngredientExists(recipeId, ingredientId)){

            String savedUnit =
                    getIngredientUnit(recipeId, ingredientId);

            if (!savedUnit.equals(ingredient.getUnit().name())) {

                System.out.println(
                        "This ingredient already exists with unit "
                                + savedUnit +
                                ". Please use the same unit."
                );

                return;
            }


            String update =
                    "UPDATE recipe_ingredients " +
                            "SET amount = amount + ? " +
                            "WHERE recipe_id=? AND ingredient_id=?";



            try(

                    Connection connection = DatabaseConnection.getConnection();

                    PreparedStatement ps =
                            connection.prepareStatement(update)

            ){


                ps.setDouble(1, ingredient.getAmount());

                ps.setInt(2, recipeId);

                ps.setInt(3, ingredientId);


                ps.executeUpdate();


            }catch(SQLException e){

                e.printStackTrace();

            }


            return;

        }



        String sql =
                "INSERT INTO recipe_ingredients(recipe_id, ingredient_id, amount, unit) " +
                        "VALUES(?,?,?,?)";



        try(

                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ){


            ps.setInt(1, recipeId);

            ps.setInt(2, ingredientId);

            ps.setDouble(3, ingredient.getAmount());

            ps.setString(4, ingredient.getUnit().name());



            ps.executeUpdate();



        }catch(SQLException e){

            e.printStackTrace();

        }
    }


    // Saves a recipe together with all its ingredients.
    public static boolean saveCompleteRecipe(
            Recipe recipe,
            int userId
    ){
        int recipeId = saveRecipe(recipe, userId);

        if (recipeId == -1) {

            System.out.println("Recipe could not be saved.");
            return false;

        }


        for (Ingredient ingredient : recipe.getIngredients()) {


            int ingredientId = getOrCreateIngredientId(ingredient);


            if (ingredientId == -1) {

                System.out.println("Ingredient could not be saved.");
                return false;

            }


            saveRecipeIngredient(
                    recipeId,
                    ingredientId,
                    ingredient
            );

        }


        System.out.println("Complete Recipe saved successfully!");

        return true;

    }


    // Displays all ingredients of a specific recipe.
// Uses SQL JOIN to retrieve ingredient information.
    public static void showIngredients(int recipeId){

        String sql =
                "SELECT i.ingredient_name, ri.amount, ri.unit " +
                        "FROM recipe_ingredients ri " +
                        "JOIN ingredients i ON ri.ingredient_id = i.id " +
                        "WHERE ri.recipe_id=?";

        try(

                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement ps = connection.prepareStatement(sql)

        ){

            ps.setInt(1, recipeId);

            ResultSet rs = ps.executeQuery();

            System.out.println("Ingredients:");

            while(rs.next()){

                System.out.println(
                        "- " +
                                rs.getString("ingredient_name") +
                                " : " +
                                rs.getDouble("amount") +
                                " " +
                                rs.getString("unit")
                );

            }

        }catch(SQLException e){

            e.printStackTrace();

        }

    }

    // Displays all recipes created by the current user.
    public static void showMyRecipes(int userId) {


        String sql =
                "SELECT * FROM recipes WHERE user_id=?";


        try(

                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement ps = connection.prepareStatement(sql)

        ){


            ps.setInt(1, userId);



            ResultSet rs = ps.executeQuery();



            if(!rs.isBeforeFirst()){

                System.out.println("You don't have any recipes.");

                return;

            }



            while(rs.next()){


                System.out.println("----------------------");


                System.out.println(
                        "ID : " + rs.getInt("id")
                );


                System.out.println(
                        "Food Name : " + rs.getString("food_name")
                );


                System.out.println(
                        "Servings : " + rs.getInt("number_of_servings")
                );


                System.out.println(
                        "Prep Time : " + rs.getInt("prep_time") + " minutes"
                );


                System.out.println(
                        "model.Category : " + rs.getString("category")
                );


                System.out.println(
                        "Instructions : " + rs.getString("instructions")
                );

                showIngredients(rs.getInt("id"));


            }


        }catch(SQLException e){

            e.printStackTrace();

        }


    }


    // Deletes a recipe and its related records.
// Uses a transaction to keep the database consistent.
    public static boolean deleteRecipe(
            int recipeId,
            int userId
    ){


        String deleteIngredients =
                "DELETE FROM recipe_ingredients WHERE recipe_id=?";



        String deleteRecipe =
                "DELETE FROM recipes WHERE id=? AND user_id=?";



        try(

                Connection connection = DatabaseConnection.getConnection();

        ){


            connection.setAutoCommit(false);



            PreparedStatement ps1 =
                    connection.prepareStatement(deleteIngredients);



            ps1.setInt(1, recipeId);

            ps1.executeUpdate();



            PreparedStatement ps2 =
                    connection.prepareStatement(deleteRecipe);



            ps2.setInt(1, recipeId);

            ps2.setInt(2, userId);



            int result = ps2.executeUpdate();



            if(result > 0){


                connection.commit();


                System.out.println(
                        "Recipe deleted successfully!"
                );


                return true;


            }else{


                connection.rollback();


                System.out.println(
                        "Recipe not found or access denied."
                );


            }



        }catch(SQLException e){


            e.printStackTrace();


        }


        return false;

    }


    // Updates the recipe information and its ingredients.
// Replaces the old ingredients with the new ones.
    public static boolean updateRecipe(
            int recipeId,
            int userId,
            Recipe recipe
    ) {


        String sql =
                "UPDATE recipes SET food_name=?, number_of_servings=?, prep_time=?, category=?, instructions=? " +
                        "WHERE id=? AND user_id=?";



        try(

                Connection connection = DatabaseConnection.getConnection();

                PreparedStatement ps = connection.prepareStatement(sql)

        ){


            ps.setString(1, recipe.getFoodName());

            ps.setInt(2, recipe.getNumberOfServings());

            ps.setInt(3, recipe.getPrepTime());

            ps.setString(4, recipe.getCategory().toString());

            ps.setString(5, recipe.getInstructions());


            ps.setInt(6, recipeId);

            ps.setInt(7, userId);



            int result = ps.executeUpdate();



            if(result > 0){

                String deleteSql =
                        "DELETE FROM recipe_ingredients WHERE recipe_id=?";

                PreparedStatement deletePs =
                        connection.prepareStatement(deleteSql);

                deletePs.setInt(1, recipeId);

                deletePs.executeUpdate();

                for(Ingredient ingredient : recipe.getIngredients()){

                    int ingredientId =
                            getOrCreateIngredientId(ingredient);

                    saveRecipeIngredient(
                            recipeId,
                            ingredientId,
                            ingredient
                    );

                }


                System.out.println("Recipe updated successfully!");

                return true;


            }else{


                System.out.println("Recipe not found or you don't have permission.");

                return false;

            }



        }catch(SQLException e){

            e.printStackTrace();

        }


        return false;

    }


    public static void searchByName(String name) {


        String sql =
                "SELECT * FROM recipes WHERE food_name LIKE ?";


        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ){


            ps.setString(1, "%" + name + "%");


            ResultSet rs = ps.executeQuery();



            if(!rs.isBeforeFirst()){

                System.out.println("No recipe found.");

                return;

            }



            while(rs.next()){


                System.out.println("--------------------");

                System.out.println(
                        "ID : " + rs.getInt("id")
                );

                System.out.println(
                        "Food Name : " + rs.getString("food_name")
                );

                System.out.println(
                        "Servings : " + rs.getInt("number_of_servings")
                );

                System.out.println(
                        "Prep Time : " + rs.getInt("prep_time")
                );

                System.out.println(
                        "model.Category : " + rs.getString("category")
                );

                System.out.println(
                        "Instructions : " + rs.getString("instructions")
                );
                showIngredients(rs.getInt("id"));

            }





        }catch(SQLException e){

            e.printStackTrace();

        }


    }

    public static void searchByCategory(String category) {


        String sql =
                "SELECT * FROM recipes WHERE category=?";


        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ){


            ps.setString(1, category);



            ResultSet rs = ps.executeQuery();



            if(!rs.isBeforeFirst()){

                System.out.println("No recipe found.");

                return;

            }



            while(rs.next()){


                System.out.println("--------------------");


                System.out.println(
                        "Food Name : " + rs.getString("food_name")
                );


                System.out.println(
                        "Category : " + rs.getString("category")
                );


                System.out.println(
                        "Instructions : " + rs.getString("instructions")
                );


            }



        }catch(SQLException e){

            e.printStackTrace();

        }

    }

    public static void searchByIngredient(String ingredientName){


        String sql =
                "SELECT recipes.* FROM recipes " +
                        "JOIN recipe_ingredients " +
                        "ON recipes.id = recipe_ingredients.recipe_id " +
                        "JOIN ingredients " +
                        "ON recipe_ingredients.ingredient_id = ingredients.id " +
                        "WHERE ingredients.ingredient_name LIKE ?";



        try(
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ){


            ps.setString(
                    1,
                    "%" + ingredientName + "%"
            );



            ResultSet rs = ps.executeQuery();



            if(!rs.isBeforeFirst()){

                System.out.println("No recipe found.");

                return;

            }



            while(rs.next()){


                System.out.println("--------------------");


                System.out.println(
                        "Food Name : " +
                                rs.getString("food_name")
                );


                System.out.println(
                        "Instructions : " +
                                rs.getString("instructions")
                );

                showIngredients(rs.getInt("id"));


            }



        }catch(SQLException e){

            e.printStackTrace();

        }


    }


//** Bonus Section

    // Displays the user's most frequently used recipe category.
// Uses GROUP BY, COUNT, ORDER BY, and LIMIT.
    public static void showFavoriteCategory(int userId) {

        String sql =
                "SELECT category, COUNT(*) total " +
                        "FROM recipes " +
                        "WHERE user_id=? " +
                        "GROUP BY category " +
                        "ORDER BY total DESC " +
                        "LIMIT 1";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println(
                        "Favorite Category : "
                                + rs.getString("category")
                );

            } else {

                System.out.println("No recipes.");

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    // Displays the total number of recipes created by the user.
    public static void showRecipeStatistics(int userId) {

        String sql = "SELECT COUNT(*) AS total FROM recipes WHERE user_id=?";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                System.out.println("\n====== STATISTICS ======");

                System.out.println("Total Recipes : " + rs.getInt("total"));

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    // Displays the number of recipes in each category.
// Groups recipes by category using SQL.
    public static void showRecipesPerCategory(int userId) {

        String sql =
                "SELECT category, COUNT(*) total " +
                        "FROM recipes " +
                        "WHERE user_id=? " +
                        "GROUP BY category";

        try (
                Connection connection = DatabaseConnection.getConnection();
                PreparedStatement ps = connection.prepareStatement(sql)
        ) {

            ps.setInt(1, userId);

            ResultSet rs = ps.executeQuery();

            System.out.println("\nRecipes Per Category");

            if (!rs.isBeforeFirst()) {
                System.out.println("No recipes found.");
                return;
            }

            while (rs.next()) {

                System.out.println(
                        rs.getString("category")
                                + " : "
                                + rs.getInt("total")
                );

            }

        } catch (SQLException e) {

            e.printStackTrace();

        }

    }


    // Displays the ID and name of all recipes.
    public static void showAllRecipes(){


        String sql =
                "SELECT id, food_name FROM recipes";


        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql);

                ResultSet rs =
                        ps.executeQuery()

        ){


            System.out.println(
                    "\n====== AVAILABLE RECIPES ======"
            );

            if (!rs.isBeforeFirst()) {
                System.out.println("No recipes available.");
                return;
            }

            while(rs.next()){


                System.out.println(
                        "ID : "
                                +
                                rs.getInt("id")
                                +
                                " | Name : "
                                +
                                rs.getString("food_name")
                );


            }


        }catch(SQLException e){

            e.printStackTrace();

        }

    }


        }


























