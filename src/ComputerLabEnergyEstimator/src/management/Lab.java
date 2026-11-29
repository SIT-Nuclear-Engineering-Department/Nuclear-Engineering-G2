package management;

import equipment.Equipment;
import java.util.ArrayList;

/**
 * Represents a computer laboratory and the equipment it contains.
 * <p>
 * A Lab stores its name and keeps all of its equipment in a list.
 * Other classes, such as EquipmentManager, EnergyCalculator and
 * ReportGenerator, work with this list.
 */
public class Lab {

    /** The name of the laboratory. */
    private String labName;

    /** All equipment currently stored in the laboratory. */
    private ArrayList<Equipment> equipmentList;

    /**
     * Creates a new laboratory with the given name and an empty
     * equipment list.
     *
     * @param labName the name of the laboratory
     */
    public Lab(String labName) {
        this.labName = labName;
        equipmentList = new ArrayList<>();
    }

    /**
     * Returns the name of the laboratory.
     *
     * @return the laboratory name
     */
    public String getLabName() {
        return labName;
    }

    /**
     * Returns the list of equipment in the laboratory.
     * <p>
     * The actual list is returned, not a copy, so any change made to it
     * (for example removing an item) directly affects this laboratory.
     *
     * @return the list of all equipment in the lab
     */
    public ArrayList<Equipment> getEquipmentList() {
        return equipmentList;
    }

    /**
     * Adds a piece of equipment to the laboratory.
     * <p>
     * This method does not check for duplicate IDs. That check is done
     * by EquipmentManager before this method is called.
     *
     * @param equipment the equipment to add
     */
    public void addEquipment(Equipment equipment) {
        equipmentList.add(equipment);
    }

    /**
     * Displays the information of every piece of equipment in the
     * laboratory, with a separator line after each one.
     * <p>
     * Nothing is printed if the laboratory has no equipment.
     */
    public void displayAllEquipment() {

        for (Equipment equipment : equipmentList) {
            equipment.displayInformation();
            System.out.println("----------------------");
        }
    }
}
