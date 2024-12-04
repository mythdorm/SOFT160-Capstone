package edu.unl.cse.soft160.group03.burnplan.evaluator;

public class Supply {
    private String itemName;
    private double quantityOfItem;
    private Integer capacityOfItem;
    private String unitOfMeasurement;

    public String getItemName() {
        return itemName;
    }

    public void setItemName(String itemName) {
        this.itemName = itemName;
    }

    public double getQuantityOfItem() {
        return quantityOfItem;
    }

    public void setQuantityOfItem(int quantityOfItem) {
        this.quantityOfItem = quantityOfItem;
    }

    public Integer getCapacityOfItem() {
        return capacityOfItem;
    }

    public void setCapacityOfItem(Integer capacityOfItem) {
        this.capacityOfItem = capacityOfItem;
    }

    public String getUnitOfMeasurement() {
        return unitOfMeasurement;
    }

    public void setUnitOfMeasurement(String unitOfMeasurement) {
        this.unitOfMeasurement = unitOfMeasurement;
    }

    public Supply(String itemName, int quantityOfItem, Integer capacityOfItem, String unitOfMeasurement) {
        this.itemName = itemName;
        this.quantityOfItem = quantityOfItem;
        this.capacityOfItem = capacityOfItem;
        this.unitOfMeasurement = unitOfMeasurement;
    }
}
