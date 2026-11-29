
package interfaces;

public interface EnergyConsumable {

    double calculateDailyEnergy();

    double calculateMonthlyEnergy(int operatingDays);

    double calculateYearlyEnergy(int operatingDays);
}

