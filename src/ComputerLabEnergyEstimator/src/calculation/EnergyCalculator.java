
package calculation;

import equipment.Equipment;
import management.Lab;

public class EnergyCalculator {

    private double electricityRate;
    private int operatingDays;

    public EnergyCalculator(double electricityRate, int operatingDays) {
        this.electricityRate = electricityRate;
        this.operatingDays = operatingDays;
    }

    // Calculate daily electricity cost
    public double calculateDailyCost(Equipment equipment) {
        return equipment.calculateDailyEnergy() * electricityRate;
    }

    // Calculate monthly electricity cost
    public double calculateMonthlyCost(Equipment equipment) {
        return equipment.calculateMonthlyEnergy(operatingDays) * electricityRate;
    }

    // Calculate yearly electricity cost
    public double calculateYearlyCost(Equipment equipment) {
        return equipment.calculateYearlyEnergy(operatingDays) * electricityRate;
    }

    // Calculate total daily energy consumption of the lab
    public double calculateTotalDailyEnergy(Lab lab) {

        double total = 0;

        for (Equipment equipment : lab.getEquipmentList()) {
            total += equipment.calculateDailyEnergy();
        }

        return total;
    }

    // Calculate total monthly energy consumption of the lab
    public double calculateTotalMonthlyEnergy(Lab lab) {
        return calculateTotalDailyEnergy(lab) * operatingDays;
    }

    // Calculate total yearly energy consumption of the lab
    public double calculateTotalYearlyEnergy(Lab lab) {
        return calculateTotalMonthlyEnergy(lab) * 12;
    }

    public double calculateTotalMonthlyCost(Lab lab) {
        return calculateTotalMonthlyEnergy(lab) * electricityRate;
    }

    public double getElectricityRate() {
        return electricityRate;
    }

    public int getOperatingDays() {
        return operatingDays;
    }
}

