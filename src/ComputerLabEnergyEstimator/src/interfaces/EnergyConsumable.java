
package interfaces;

/**
 * Contract for equipment or devices that consume electrical energy (measured in kWh).
 */
public interface EnergyConsumable {

    // Calculates daily energy consumption in kilowatt-hours (kWh)
    double calculateDailyEnergy();

    // Calculates monthly energy consumption in kWh for the given operating days
    double calculateMonthlyEnergy(int operatingDays);

    // Calculates yearly energy consumption in kWh based on monthly operating days
    double calculateYearlyEnergy(int operatingDays);
}
