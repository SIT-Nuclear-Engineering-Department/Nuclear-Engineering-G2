import equipment.*;
import management.*;
import calculation.*;
import reporting.*;
import java.util.Scanner;

// menu class for running the lab energy estimator and handling user input
public class Menu {

    private Scanner input;
    private Lab lab;
    private EquipmentManager manager;
    private EnergyCalculator calculator;
    private ReportGenerator reportGenerator;

    public Menu() {

        input = new Scanner(System.in);

        lab = new Lab("Computer Laboratory");
        manager = new EquipmentManager(lab);

        // default rate and operating days unless user wants to customize
        double rate = 5.00;
        int days = 26;

        System.out.print("\nCustomize electricity rate and operating days? (y/n): ");
        String answer = input.nextLine().strip();

        // if user types y, ask for custom rate and days 
        if (answer.equalsIgnoreCase("y")) {
            rate = readDoubleInRange("Enter electricity rate per kWh: ", 0.01, 1000.0);
            days = readIntInRange("Enter operating days per month (1-31): ", 1, 31);
        }

        calculator = new EnergyCalculator(rate, days);

        reportGenerator = new ReportGenerator(lab, calculator);

        FileManager.loadEquipment(lab);
    }

    public void displayMenu() {

        int choice;

        // keep showing menu until user chooses 8 to exit
        do {
            System.out.println("\n===== COMPUTER LAB ENERGY ESTIMATOR =====");
            System.out.println("1. Add Equipment");
            System.out.println("2. View All Equipment");
            System.out.println("3. Search Equipment");
            System.out.println("4. Update Equipment");
            System.out.println("5. Delete Equipment");
            System.out.println("6. Generate Energy Report");
            System.out.println("7. Save Equipment Data");
            System.out.println("8. Exit");

            choice = readIntInRange("Enter your choice (1-8): ", 1, 8);

            switch (choice) {

                case 1:
                    addEquipment();
                    break;

                case 2:
                    lab.displayAllEquipment();
                    break;

                case 3:
                    searchEquipment();
                    break;

                case 4:
                    updateEquipment();
                    break;

                case 5:
                    deleteEquipment();
                    break;

                case 6:
                    reportGenerator.generateReport();
                    reportGenerator.displayReport();
                    break;

                case 7:
                    FileManager.saveEquipment(lab);
                    break;

                case 8:
                    // before exiting the program, save data
                    FileManager.saveEquipment(lab);
                    System.out.println("Thank you for using the application!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 8);
    }

    private void addEquipment() {

        System.out.println("\nSelect Equipment Type:");
        System.out.println("1. Computer");
        System.out.println("2. Monitor");
        System.out.println("3. Printer");
        System.out.println("4. Fan");
        System.out.println("5. Light");
        System.out.println("6. Air Conditioner");

        int type = readIntInRange("Choose equipment type (1-6): ", 1, 6);

        String id = readNonEmptyText("Equipment ID: ");

        String name = readNonEmptyText("Equipment Name: ");

        double power = readDoubleInRange("Power Rating (W): ", 0.1, 100000.0);

        int quantity = readIntInRange("Quantity: ", 1, 10000);

        double hours = readDoubleInRange("Operating Hours per Day (0.1 - 24): ", 0.1, 24.0);

        equipment.Equipment newEquipment = null;

        // create the matching equipment object
        switch (type) {

            case 1:
                newEquipment = new equipment.Computer(id, name, power, quantity, hours);
                break;

            case 2:
                newEquipment = new equipment.Monitor(id, name, power, quantity, hours);
                break;

            case 3:
                newEquipment = new equipment.Printer(id, name, power, quantity, hours);
                break;

            case 4:
                newEquipment = new equipment.Fan(id, name, power, quantity, hours);
                break;

            case 5:
                newEquipment = new equipment.Light(id, name, power, quantity, hours);
                break;

            case 6:
                newEquipment = new equipment.AirConditioner(id, name, power, quantity, hours);
                break;

            default:
                System.out.println("Invalid equipment type.");
                return;
        }

        manager.addEquipment(newEquipment);
    }

    private void searchEquipment() {

        String id = readNonEmptyText("Enter equipment ID: ");

        equipment.Equipment result = manager.searchEquipment(id);

        if (result != null) {
            result.displayInformation();
        } else {
            System.out.println("Equipment not found.");
        }
    }

    private void updateEquipment() {

        String id = readNonEmptyText("Enter equipment ID: ");

        String name = readNonEmptyText("New equipment name: ");

        double power = readDoubleInRange("New power rating (W): ", 0.1, 100000.0);

        int quantity = readIntInRange("New quantity: ", 1, 10000);

        double hours = readDoubleInRange("New operating hours (0.1 - 24): ", 0.1, 24.0);

        if (manager.updateEquipment(id, name, power, quantity, hours)) {
            System.out.println("Equipment updated successfully!");
        } else {
            System.out.println("Equipment not found.");
        }
    }

    private void deleteEquipment() {

        String id = readNonEmptyText("Enter equipment ID: ");

        if (manager.deleteEquipment(id)) {
            System.out.println("Equipment deleted successfully!");
        } else {
            System.out.println("Equipment not found.");
        }
    }

    // make sure id or name is not empty
    private String readNonEmptyText(String prompt) {
        System.out.print(prompt);
        String text = input.nextLine().trim();

        while (text.isEmpty()) {
            System.out.print("Cannot be blank. " + prompt);
            text = input.nextLine().trim();
        }
        return text;
    }

    // keep asking until user enters a valid integer in range
    private int readIntInRange(String prompt, int min, int max) {
        int value;

        while (true) {
            System.out.print(prompt);
            while (!input.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                input.next();
            }
            value = input.nextInt();
            input.nextLine(); // clear extra newline

            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Enter a value between " + min + " and " + max + ".");
        }
    }

    // keep asking until user enters a valid decimal number in range
    private double readDoubleInRange(String prompt, double min, double max) {
        double value;

        while (true) {
            System.out.print(prompt);
            while (!input.hasNextDouble()) {
                System.out.print("Please enter a valid decimal number: ");
                input.next();
            }
            value = input.nextDouble();
            input.nextLine(); // clear extra newline

            if (value >= min && value <= max) {
                return value;
            }
            System.out.println("Enter a value between " + min + " and " + max + ".");
        }
    }
}
