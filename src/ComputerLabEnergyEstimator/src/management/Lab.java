package management;

import equipment.Equipment;
import java.util.ArrayList;

public class Lab {

    private String labName;
    private ArrayList<Equipment> equipmentList;

    public Lab(String labName) {
        this.labName = labName;
        equipmentList = new ArrayList<>();
    }

    public String getLabName() {
        return labName;
    }

    public ArrayList<Equipment> getEquipmentList() {
        return equipmentList;
    }

    public void addEquipment(Equipment equipment) {
        equipmentList.add(equipment);
    }

    public void displayAllEquipment() {

        for (Equipment equipment : equipmentList) {
            equipment.displayInformation();
            System.out.println("----------------------");
        }
    }
}

