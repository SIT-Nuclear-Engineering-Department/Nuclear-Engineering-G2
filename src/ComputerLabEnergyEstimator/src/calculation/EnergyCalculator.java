package calculation;

import equipment.Equipment;
import management.Lab;

/**
 * Computes energy consumption and electricity costs for individual
 * {@link Equipment} items and entire {@link Lab} setups.
 */
public class EnergyCalculator {

    private double electricityRate;
    private int operatingDays;

    /**
     * Creates an {@code EnergyCalculator} with the given electricity rate and
     * monthly operating day count.
     *
     * @param electricityRate cost per unit of energy (for example, per kWh)
     * @param operatingDays   number of operating days per month
     */
    public EnergyCalculator(double electricityRate, int operatingDays) {
        this.electricityRate = electricityRate;
        this.operatingDays = operatingDays;
    }

    /**
     * Calculates the daily electricity cost for a single piece of equipment.
     *
     * @param equipment target equipment item
     * @return estimated daily electricity cost
     */
    public double calculateDailyCost(Equipment equipment) {
        return equipment.calculateDailyEnergy() * electricityRate;
    }

    /**
     * Calculates the monthly electricity cost for a single piece of equipment
     * based on the configured operating days.
     *
     * @param equipment target equipment item
     * @return estimated monthly electricity cost
     */
    public double calculateMonthlyCost(Equipment equipment) {
        return equipment.calculateMonthlyEnergy(operatingDays) * electricityRate;
    }

    /**
     * Calculates the yearly electricity cost for a single piece of equipment
     * based on the configured operating days.
     *
     * @param equipment target equipment item
     * @return estimated yearly electricity cost
     */
    public double calculateYearlyCost(Equipment equipment) {
        return equipment.calculateYearlyEnergy(operatingDays) * electricityRate;
    }

    /**
     * Calculates the combined daily energy consumption across all equipment in a lab.
     *
     * @param lab laboratory containing the equipment list
     * @return total daily energy consumption for the lab
     */
    public double calculateTotalDailyEnergy(Lab lab) {

        double total = 0;

        // Sum daily energy across every item currently registered in the lab
        for (Equipment equipment : lab.getEquipmentList()) {
            total += equipment.calculateDailyEnergy();
        }

        return total;
    }

    /**
     * Calculates the total monthly energy consumption of a lab using the
     * configured number of operating days.
     *
     * @param lab laboratory whose monthly energy is calculated
     * @return total monthly energy consumption for the lab
     */
    public double calculateTotalMonthlyEnergy(Lab lab) {
        return calculateTotalDailyEnergy(lab) * operatingDays;
    }

    /**
     * Calculates the total yearly energy consumption of a lab assuming a
     * 12-month year.
     *
     * @param lab laboratory whose yearly energy is calculated
     * @return total yearly energy consumption for the lab
     */
    public double calculateTotalYearlyEnergy(Lab lab) {
        return calculateTotalMonthlyEnergy(lab) * 12;
    }

    /**
     * Calculates the total monthly electricity cost for all equipment in a lab.
     *
     * @param lab laboratory whose monthly cost is calculated
     * @return total monthly electricity cost for the lab
     */
    public double calculateTotalMonthlyCost(Lab lab) {
        return calculateTotalMonthlyEnergy(lab) * electricityRate;
    }

    /**
     * Returns the electricity rate used for cost calculations.
     *
     * @return configured electricity rate
     */
    public double getElectricityRate() {
        return electricityRate;
    }

    /**
     * Returns the number of operating days per month used in calculations.
     *
     * @return configured operating days
     */
    public int getOperatingDays() {
        return operatingDays;
    }
}
