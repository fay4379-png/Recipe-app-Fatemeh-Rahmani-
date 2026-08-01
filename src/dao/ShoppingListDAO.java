package dao;

import database.DatabaseConnection;

import java.sql.*;


public class ShoppingListDAO {

    public static void generateShoppingList(
            int userId,
            String weekDate
    ){


        String deleteSql =
                "DELETE FROM shopping_list " +
                        "WHERE user_id=? AND week_start_date=?";


        String sql =

                "SELECT " +
                        "ingredients.id, " +
                        "ingredients.ingredient_name, " +
                        "SUM(recipe_ingredients.amount) AS total_amount, " +
                        "recipe_ingredients.unit " +

                        "FROM meal_plans " +

                        "JOIN recipes " +
                        "ON meal_plans.recipe_id = recipes.id " +

                        "JOIN recipe_ingredients " +
                        "ON recipes.id = recipe_ingredients.recipe_id " +

                        "JOIN ingredients " +
                        "ON recipe_ingredients.ingredient_id = ingredients.id " +

                        "WHERE meal_plans.user_id=? " +
                        "AND meal_plans.week_start_date=? " +

                        "GROUP BY ingredients.id, recipe_ingredients.unit";


        String insertSql =
                "INSERT INTO shopping_list " +
                        "(user_id, ingredient_id, amount, unit, is_bought, week_start_date) " +
                        "VALUES(?,?,?,?,?,?)";



        try(

                Connection connection =
                        DatabaseConnection.getConnection();


                PreparedStatement deletePs =
                        connection.prepareStatement(deleteSql);


                PreparedStatement ps =
                        connection.prepareStatement(sql);


                PreparedStatement insertPs =
                        connection.prepareStatement(insertSql)

        ){


            deletePs.setInt(1,userId);

            deletePs.setString(2,weekDate);

            deletePs.executeUpdate();


            ps.setInt(1,userId);

            ps.setString(2,weekDate);


            ResultSet rs = ps.executeQuery();



            boolean hasItem = false;

            while(rs.next()){
                hasItem = true;


                int ingredientId = rs.getInt("id");


                double amount = rs.getDouble("total_amount");


                String unit = rs.getString("unit");



                insertPs.setInt(1, userId);
                insertPs.setInt(2, ingredientId);
                insertPs.setDouble(3, amount);
                insertPs.setString(4, unit);
                insertPs.setBoolean(5, false);
                insertPs.setString(6, weekDate);


                insertPs.executeUpdate();



                System.out.println("----------------");


                System.out.println(
                        "Ingredient : "
                                +
                                rs.getString("ingredient_name")
                );


                System.out.println(
                        "Amount : "
                                +
                                amount
                                +
                                " "
                                +
                                unit);
            }

            if(!hasItem){

                System.out.println(
                        "No ingredients found for this week."
                );

            }else{

                System.out.println(
                        "Shopping list saved successfully!"
                );

            }



        }catch(SQLException e){

            e.printStackTrace();

        }


    }

    public static void markAsBought(int shoppingItemId){


        String sql =
                "UPDATE shopping_list " +
                        "SET is_bought=true " +
                        "WHERE id=?";


        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ){


            ps.setInt(1,shoppingItemId);


            int result =
                    ps.executeUpdate();

            if(result>0){

                System.out.println("Item marked as bought!");

            }else{

                System.out.println("Item not found.");

            }

        }catch(SQLException e){

            e.printStackTrace();

        }





    }

    public static void deleteItem(int shoppingItemId){


        String sql =
                "DELETE FROM shopping_list WHERE id=?";


        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ){


            ps.setInt(1,shoppingItemId);

            int result = ps.executeUpdate();

            if(result > 0){

                System.out.println("Item deleted!");

            }else{

                System.out.println("Item not found.");

            }


        }catch(SQLException e){

            e.printStackTrace();

        }

    }

    public static void showShoppingList(
            int userId,
            String weekDate
    ){


        String sql =
                "SELECT shopping_list.id, " +
                        "ingredients.ingredient_name, " +
                        "shopping_list.amount, " +
                        "shopping_list.unit, " +
                        "shopping_list.is_bought " +
                        "FROM shopping_list " +
                        "JOIN ingredients " +
                        "ON shopping_list.ingredient_id = ingredients.id " +
                        "WHERE shopping_list.user_id=? " +
                        "AND shopping_list.week_start_date=?";



        try(
                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ){


            ps.setInt(1, userId);

            ps.setString(2, weekDate);


            ResultSet rs =
                    ps.executeQuery();



            System.out.println("\n====== SHOPPING LIST ======");

            boolean empty = true;

            while(rs.next()){

                empty = false;

                System.out.println(
                        "ID: "
                                + rs.getInt("id")
                );


                System.out.println(
                        "Ingredient: "
                                + rs.getString("ingredient_name")
                );


                System.out.println(
                        "Amount: "
                                + rs.getDouble("amount")
                );


                System.out.println(
                        "Unit: "
                                + rs.getString("unit")
                );


                System.out.println(
                        "Bought: "
                                + rs.getBoolean("is_bought")
                );


                System.out.println("---------------------");


            }

            if(empty){

                System.out.println(
                        "Shopping list is empty."
                );
            }

        }catch(SQLException e){

            e.printStackTrace();

        }


    }

}