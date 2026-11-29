import equipment.*;
import management.*;
import calculation.*;
import reporting.*;
import java.util.Scanner;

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

        calculator = new EnergyCalculator(5.00, 26);

        reportGenerator = new ReportGenerator(lab, calculator);

        FileManager.loadEquipment(lab);
    }

    public void displayMenu() {

        int choice;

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

            System.out.print("Enter your choice: ");

            while (!input.hasNextInt()) {
                System.out.print("Please enter a valid number: ");
                input.next();
            }

            choice = input.nextInt();
            input.nextLine();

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

        int type = input.nextInt();
        input.nextLine();

        System.out.print("Equipment ID: ");
        String id = input.nextLine();

        System.out.print("Equipment Name: ");
        String name = input.nextLine();

        System.out.print("Power Rating (W): ");
        double power = input.nextDouble();

        System.out.print("Quantity: ");
        int quantity = input.nextInt();

        System.out.print("Operating Hours per Day: ");
        double hours = input.nextDouble();
        input.nextLine();

        equipment.Equipment newEquipment = null;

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

        System.out.print("Enter equipment ID: ");
        String id = input.nextLine();

        equipment.Equipment result = manager.searchEquipment(id);

        if (result != null) {
            result.displayInformation();
        } else {
            System.out.println("Equipment not found.");
        }
    }

    private void updateEquipment() {

        System.out.print("Enter equipment ID: ");
        String id = input.nextLine();

        System.out.print("New equipment name: ");
        String name = input.nextLine();

        System.out.print("New power rating: ");
        double power = input.nextDouble();

        System.out.print("New quantity: ");
        int quantity = input.nextInt();

        System.out.print("New operating hours: ");
        double hours = input.nextDouble();
        input.nextLine();

        if (manager.updateEquipment(id, name, power, quantity, hours)) {
            System.out.println("Equipment updated successfully!");
        } else {
            System.out.println("Equipment not found.");
        }
    }

    private void deleteEquipment() {

        System.out.print("Enter equipment ID: ");
        String id = input.nextLine();

        if (manager.deleteEquipment(id)) {
            System.out.println("Equipment deleted successfully!");
        } else {
            System.out.println("Equipment not found.");
        }
    }
}

