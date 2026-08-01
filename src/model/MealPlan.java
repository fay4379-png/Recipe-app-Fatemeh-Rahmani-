package model;

public class MealPlan {


    private int id;
    private int userId;
    private int recipeId;
    private DayOfWeek dayOfWeek;
    private MealType mealType;
    private String weekStartDate;



    public MealPlan(
            int userId,
            int recipeId,
            DayOfWeek dayOfWeek,
            MealType mealType,
            String weekStartDate
    )
    {
        this.userId = userId;
        this.recipeId = recipeId;
        this.dayOfWeek = dayOfWeek;
        this.mealType = mealType;
        this.weekStartDate = weekStartDate;
    }


    public int getId() {
        return id;
    }


    public int getUserId() {
        return userId;
    }


    public int getRecipeId() {
        return recipeId;
    }


    public DayOfWeek getDayOfWeek() {
        return dayOfWeek;
    }


    public MealType getMealType() {
        return mealType;
    }

    public String getWeekStartDate() {
        return weekStartDate;
    }


}