
package equipment;

import interfaces.EnergyConsumable;

public abstract class Equipment implements EnergyConsumable {

    // Common attributes of all equipment
    private String equipmentId;
    private String equipmentName;
    private double powerRating;
    private int quantity;
    private double operatingHours;

    // Constructor
    public Equipment(String equipmentId, String equipmentName,
                     double powerRating, int quantity,
                     double operatingHours) {

        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.powerRating = powerRating;
        this.quantity = quantity;
        this.operatingHours = operatingHours;
    }

    // Getters
    public String getEquipmentId() {
        return equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public double getPowerRating() {
        return powerRating;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getOperatingHours() {
        return operatingHours;
    }

    // Setters
    public void setEquipmentName(String equipmentName) {
        this.equipmentName = equipmentName;
    }

    public void setPowerRating(double powerRating) {
        this.powerRating = powerRating;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setOperatingHours(double operatingHours) {
        this.operatingHours = operatingHours;
    }

    // Calculate daily energy consumption
    @Override
    public double calculateDailyEnergy() {
        return (powerRating * quantity * operatingHours) / 1000;
    }

    // Calculate monthly energy consumption
    @Override
    public double calculateMonthlyEnergy(int operatingDays) {
        return calculateDailyEnergy() * operatingDays;
    }

    // Calculate yearly energy consumption
    @Override
    public double calculateYearlyEnergy(int operatingDays) {
        return calculateMonthlyEnergy(operatingDays) * 12;
    }

    // Display equipment information
    public void displayInformation() {
        System.out.println("Equipment ID: " + equipmentId);
        System.out.println("Equipment Name: " + equipmentName);
        System.out.println("Power Rating: " + powerRating + " W");
        System.out.println("Quantity: " + quantity);
        System.out.println("Operating Hours: " + operatingHours);
    }
}

