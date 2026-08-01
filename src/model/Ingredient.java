package model;

public class Ingredient {

    private String nameOfMaterial;
    private double amount;
    private Unit unit;

    public Ingredient(String nameOfMaterial, double amount, Unit unit) {

        setNameOfMaterial(nameOfMaterial);
        setAmount(amount);
        setUnit(unit);

    }

    public String getNameOfMaterial() {
        return nameOfMaterial;
    }

    public double getAmount() {
        return amount;
    }

    public Unit getUnit() {
        return unit;
    }

    public void setNameOfMaterial(String nameOfMaterial) {

        if (nameOfMaterial == null || nameOfMaterial.trim().isEmpty()) {
            throw new IllegalArgumentException("model.Ingredient name cannot be empty.");
        }

        this.nameOfMaterial = nameOfMaterial.trim();

    }

    public void setAmount(double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }

        this.amount = amount;

    }

    public void setUnit(Unit unit) {

        if (unit == null) {
            throw new IllegalArgumentException("model.Unit cannot be null.");
        }

        this.unit = unit;

    }

    @Override
    public String toString() {

        return nameOfMaterial + " - " + amount + " " + unit;

    }

}