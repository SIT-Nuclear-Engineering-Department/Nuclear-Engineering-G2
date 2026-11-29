package reporting;

import equipment.Equipment;
import management.Lab;
import calculation.EnergyCalculator;
import interfaces.Reportable;

public class ReportGenerator implements Reportable {

    private Lab lab;
    private EnergyCalculator calculator;

    public ReportGenerator(Lab lab, EnergyCalculator calculator) {
        this.lab = lab;
        this.calculator = calculator;
    }

    @Override
    public void generateReport() {

        System.out.println("===== COMPUTER LAB ENERGY REPORT =====");

        for (Equipment equipment : lab.getEquipmentList()) {

            System.out.println("\nEquipment: " + equipment.getEquipmentName());
            System.out.println("ID: " + equipment.getEquipmentId());

            System.out.printf("Daily Energy: %.2f kWh%n",
                    equipment.calculateDailyEnergy());

            System.out.printf("Monthly Energy: %.2f kWh%n",
                    equipment.calculateMonthlyEnergy(calculator.getOperatingDays()));

            System.out.printf("Monthly Cost: %.2f%n",
                    calculator.calculateMonthlyCost(equipment));
        }
    }

    @Override
    public void displayReport() {

        System.out.println("\n===== LAB TOTALS =====");

        System.out.printf("Total Daily Energy: %.2f kWh%n",
                calculator.calculateTotalDailyEnergy(lab));

        System.out.printf("Total Monthly Energy: %.2f kWh%n",
                calculator.calculateTotalMonthlyEnergy(lab));

        System.out.printf("Total Yearly Energy: %.2f kWh%n",
                calculator.calculateTotalYearlyEnergy(lab));

        System.out.printf("Total Monthly Cost: %.2f%n",
                calculator.calculateTotalMonthlyCost(lab));
    }
}

