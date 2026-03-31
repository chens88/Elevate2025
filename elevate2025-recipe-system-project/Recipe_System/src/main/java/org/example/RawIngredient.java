package org.example;

public class RawIngredient implements Ingredient {

    private String name;
    private double price; //per unit
    private int quantityPerUnit;
    private String supplierName;
    private String unit;


    public RawIngredient(String name, double price, int quantityPerUnit, String supplierName, String unit) {
        this.name = name;
        this.price = price;
        this.quantityPerUnit = quantityPerUnit;
        this.supplierName = supplierName;
        this.unit = unit;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getUnit() {
        return unit;
    }

    @Override
    public String getIngredient(){
        return name;
    }

    public double getPrice() {return price;}

    public double setPrice(double price) {
        return this.price = price;
    }

    public int getQuantityPerUnit() {
        return quantityPerUnit;
    }

    public int setQuantityPerUnit(int quantityPerUnit) {
        return this.quantityPerUnit = quantityPerUnit;
    }

    public String setSupplierName(String supplierName){
        return this.supplierName = supplierName;
    }

    @Override
    public String getSupplierName() {
        return supplierName;
    }

    @Override
    public double getCostPerUnit(){
        return price/quantityPerUnit;
    }
}
