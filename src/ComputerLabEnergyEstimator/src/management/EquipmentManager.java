
package management;

import equipment.Equipment;

public class EquipmentManager {

    private Lab lab;

    public EquipmentManager(Lab lab) {
        this.lab = lab;
    }

    // Add new equipment
    public void addEquipment(Equipment equipment) {

        for (Equipment existing : lab.getEquipmentList()) {
            if (existing.getEquipmentId().equals(equipment.getEquipmentId())) {
                System.out.println("Equipment ID already exists!");
                return;
            }
        }

        lab.addEquipment(equipment);
        System.out.println("Equipment added successfully!");
    }

    // Search equipment by ID
    public Equipment searchEquipment(String equipmentId) {

        for (Equipment equipment : lab.getEquipmentList()) {

            if (equipment.getEquipmentId().equals(equipmentId)) {
                return equipment;
            }
        }

        return null;
    }

    // Delete equipment
    public boolean deleteEquipment(String equipmentId) {

        Equipment equipment = searchEquipment(equipmentId);

        if (equipment != null) {
            lab.getEquipmentList().remove(equipment);
            return true;
        }

        return false;
    }

    // Update equipment information
    public boolean updateEquipment(String equipmentId,
                                   String newName,
                                   double newPower,
                                   int newQuantity,
                                   double newHours) {

        Equipment equipment = searchEquipment(equipmentId);

        if (equipment != null) {

            equipment.setEquipmentName(newName);
            equipment.setPowerRating(newPower);
            equipment.setQuantity(newQuantity);
            equipment.setOperatingHours(newHours);

            return true;
        }

        return false;
    }
}

