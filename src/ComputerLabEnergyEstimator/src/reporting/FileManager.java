
package reporting;

import equipment.Equipment;
import equipment.Computer;
import equipment.Monitor;
import equipment.Printer;
import equipment.Fan;
import equipment.Light;
import equipment.AirConditioner;

import management.Lab;

import java.io.*;
import java.util.Scanner;

public class FileManager {

    private static final String FILE_PATH = "data/equipment.txt";

    // Save equipment information
    public static void saveEquipment(Lab lab) {

        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_PATH))) {

            for (Equipment equipment : lab.getEquipmentList()) {

                String type = equipment.getClass().getSimpleName();

                writer.println(
                    type + "," +
                    equipment.getEquipmentId() + "," +
                    equipment.getEquipmentName() + "," +
                    equipment.getPowerRating() + "," +
                    equipment.getQuantity() + "," +
                    equipment.getOperatingHours()
                );
            }

            System.out.println("Equipment data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving equipment data: " + e.getMessage());
        }
    }

    // Load equipment information
    public static void loadEquipment(Lab lab) {

        File file = new File(FILE_PATH);

        if (!file.exists()) {
            return;
        }

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) {

                String line = scanner.nextLine();
                String[] data = line.split(",", -1);

                if (data.length != 6) {
                    continue;
                }

                String type = data[0];
                String id = data[1];
                String name = data[2];
                double power = Double.parseDouble(data[3]);
                int quantity = Integer.parseInt(data[4]);
                double hours = Double.parseDouble(data[5]);

                Equipment equipment = null;

                switch (type) {

                    case "Computer":
                        equipment = new Computer(id, name, power, quantity, hours);
                        break;

                    case "Monitor":
                        equipment = new Monitor(id, name, power, quantity, hours);
                        break;

                    case "Printer":
                        equipment = new Printer(id, name, power, quantity, hours);
                        break;

                    case "Fan":
                        equipment = new Fan(id, name, power, quantity, hours);
                        break;

                    case "Light":
                        equipment = new Light(id, name, power, quantity, hours);
                        break;

                    case "AirConditioner":
                        equipment = new AirConditioner(id, name, power, quantity, hours);
                        break;

                    default:
                        System.out.println("Unknown equipment type: " + type);
                }

                if (equipment != null) {
                    lab.addEquipment(equipment);
                }
            }

            System.out.println("Equipment data loaded successfully!");

        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading equipment data: " + e.getMessage());
        }
    }
}

