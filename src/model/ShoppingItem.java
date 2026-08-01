package model;

public class ShoppingItem {


    private int ingredientId;

    private String ingredientName;

    private double amount;

    private Unit unit;

    private boolean bought;

    private String weekStartDate;



    public ShoppingItem(
            int ingredientId,
            String ingredientName,
            double amount,
            Unit unit,
            String weekStartDate
    )
    {
        this.ingredientId = ingredientId;
        this.ingredientName = ingredientName;
        this.amount = amount;
        this.unit = unit;
        this.weekStartDate = weekStartDate;
        this.bought = false;
    }


    public int getIngredientId() {
        return ingredientId;
    }


    public String getIngredientName() {
        return ingredientName;
    }


    public double getAmount() {
        return amount;
    }


    public Unit getUnit() {
        return unit;
    }


    public boolean isBought() {
        return bought;
    }

    public void setBought(boolean bought) { this.bought = bought;}

    public String getWeekStartDate(){ return weekStartDate;}


}