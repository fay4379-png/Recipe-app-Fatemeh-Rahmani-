package dao;

import database.DatabaseConnection;
import model.DayOfWeek;
import model.MealPlan;
import model.MealType;

import java.sql.*;

public class MealPlanDAO {

    public static boolean addMealPlan(MealPlan mealPlan){


        String sql =
                "INSERT INTO meal_plans " +
                        "(user_id, recipe_id, day_of_week, meal_type, week_start_date) " +
                        "VALUES(?,?,?,?,?)";


        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(
                                sql,
                                Statement.RETURN_GENERATED_KEYS
                        )

        ){


            ps.setInt(
                    1,
                    mealPlan.getUserId()
            );


            ps.setInt(
                    2,
                    mealPlan.getRecipeId()
            );


            ps.setString(
                    3,
                    mealPlan.getDayOfWeek().toString()
            );


            ps.setString(
                    4,
                    mealPlan.getMealType().toString()
            );


            ps.setString(
                    5,
                    mealPlan.getWeekStartDate()
            );


            ps.executeUpdate();


            ResultSet rs =
                    ps.getGeneratedKeys();


            if(rs.next()){

                int mealPlanId =
                        rs.getInt(1);

                System.out.println(
                        "Meal plan added successfully!"
                );

                System.out.println(
                        "Your Meal Plan ID: "
                                +
                                mealPlanId
                );

            }

            return true;


        }catch(SQLException e){

            e.printStackTrace();

        }


        return false;

    }

    public static void showUserMealPlans(int userId){


        String sql =
                "SELECT meal_plans.id, " +
                        "meal_plans.day_of_week, " +
                        "meal_plans.meal_type, " +
                        "recipes.food_name " +
                        "FROM meal_plans " +
                        "JOIN recipes " +
                        "ON meal_plans.recipe_id = recipes.id " +
                        "WHERE meal_plans.user_id=? " +
                        "ORDER BY meal_plans.id";



        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ){


            ps.setInt(1,userId);



            ResultSet rs =
                    ps.executeQuery();



            if(!rs.isBeforeFirst()){

                System.out.println(
                        "No meal plans found."
                );

                return;

            }



            System.out.println(
                    "\n====== YOUR MEAL PLANS ======"
            );



            while(rs.next()){


                System.out.println("--------------------");


                System.out.println(
                        "ID : "
                                +
                                rs.getInt("id")
                );


                System.out.println(
                        "Day : "
                                +
                                rs.getString("day_of_week")
                );


                System.out.println(
                        "Meal : "
                                +
                                rs.getString("meal_type")
                );


                System.out.println(
                        "model.Recipe : "
                                +
                                rs.getString("food_name")
                );


            }



        }catch(SQLException e){

            e.printStackTrace();

        }

    }

    public static boolean updateMealPlan(
            int mealPlanId,
            int userId,
            int newRecipeId,
            DayOfWeek newDay,
            MealType newMealType
    ){


        String sql =
                "UPDATE meal_plans " +
                        "SET recipe_id=?, day_of_week=?, meal_type=? " +
                        "WHERE id=? AND user_id=?";



        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ){


            ps.setInt(1,newRecipeId);
            ps.setString(2,newDay.toString());
            ps.setString(3,newMealType.toString());
            ps.setInt(4,mealPlanId);
            ps.setInt(5,userId);



            int result =
                    ps.executeUpdate();



            if(result > 0){

                System.out.println(
                        "Meal plan updated successfully!"
                );

                return true;

            }else{


                System.out.println(
                        "Meal plan not found."
                );

            }



        }catch(SQLException e){

            e.printStackTrace();

        }


        return false;

    }



    public static boolean deleteMealPlan(
            int mealPlanId,
            int userId
    ){


        String sql =
                "DELETE FROM meal_plans " +
                        "WHERE id=? AND user_id=?";



        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement ps =
                        connection.prepareStatement(sql)

        ){


            ps.setInt(1,mealPlanId);

            ps.setInt(2,userId);



            int result =
                    ps.executeUpdate();



            if(result > 0){


                System.out.println(
                        "Meal plan deleted!"
                );


                return true;


            }else{


                System.out.println(
                        "Meal plan not found."
                );

            }



        }catch(SQLException e){

            e.printStackTrace();

        }



        return false;

    }


    public static void copyWeek(
            int userId,
            String oldWeek,
            String newWeek
    ){


        String select =
                "SELECT * FROM meal_plans " +
                        "WHERE user_id=? AND week_start_date=?";



        String insert =
                "INSERT INTO meal_plans " +
                        "(user_id, recipe_id, day_of_week, meal_type, week_start_date) " +
                        "VALUES(?,?,?,?,?)";



        try(

                Connection connection =
                        DatabaseConnection.getConnection();

                PreparedStatement psSelect =
                        connection.prepareStatement(select);

                PreparedStatement psInsert =
                        connection.prepareStatement(insert)

        ){



            psSelect.setInt(1,userId);

            psSelect.setString(2,oldWeek);



            ResultSet rs =
                    psSelect.executeQuery();


            int count = 0;

            while(rs.next()){

                psInsert.setInt(
                        1,
                        userId
                );

                psInsert.setInt(
                        2,
                        rs.getInt("recipe_id")
                );

                psInsert.setString(
                        3,
                        rs.getString("day_of_week")
                );

                psInsert.setString(
                        4,
                        rs.getString("meal_type")
                );

                psInsert.setString(
                        5,
                        newWeek
                );

                psInsert.executeUpdate();
                count++;

            }



            if(count > 0){

                System.out.println(
                        "Week copied successfully!"
                );

            }else{

                System.out.println(
                        "No meals found in this week."
                );

            }



        }catch(SQLException e){

            e.printStackTrace();

        }




    }


}