package management;

import equipment.Equipment;

/**
 * Manages equipment records for a single {@link Lab} instance, handling adding,
 * searching, deleting, and updating equipment entries.
 */
public class EquipmentManager {

    private Lab lab;

    /**
     * Creates an equipment manager bound to the given lab so all operations
     * read from and modify that lab's equipment list.
     *
     * @param lab the lab whose equipment this manager manages
     */
    public EquipmentManager(Lab lab) {
        this.lab = lab;
    }

    /**
     * Adds new equipment to the lab while enforcing unique equipment IDs.
     * If the equipment ID already exists in the lab, prints a message and exits
     * without adding the new item.
     *
     * @param equipment the equipment item to add
     */
    public void addEquipment(Equipment equipment) {

        for (Equipment existing : lab.getEquipmentList()) {
            // Use .equals() rather than == to compare String IDs by value rather than object reference
            if (existing.getEquipmentId().equals(equipment.getEquipmentId())) {
                System.out.println("Equipment ID already exists!");
                return;
            }
        }

        lab.addEquipment(equipment);
        System.out.println("Equipment added successfully!");
    }

    /**
     * Searches the lab's equipment list for an item matching the given ID.
     * Matching is exact and case-sensitive, so {@code "pc1"} will not match
     * {@code "PC1"}.
     *
     * @param equipmentId the ID to search for
     * @return the matching Equipment object, or null when no item matches
     */
    public Equipment searchEquipment(String equipmentId) {

        for (Equipment equipment : lab.getEquipmentList()) {

            if (equipment.getEquipmentId().equals(equipmentId)) {
                return equipment;
            }
        }

        return null;
    }

    /**
     * Deletes equipment matching the given ID from the lab.
     *
     * @param equipmentId the ID of the equipment to remove
     * @return true if matching equipment was found and removed, or false if no
     *         matching equipment was found
     */
    public boolean deleteEquipment(String equipmentId) {

        Equipment equipment = searchEquipment(equipmentId);

        if (equipment != null) {
            lab.getEquipmentList().remove(equipment);
            return true;
        }

        return false;
    }

    /**
     * Updates an existing equipment entry's name, power rating, quantity, and
     * operating hours. The equipment ID cannot be changed (it is used to locate
     * the record).
     *
     * @param equipmentId used to locate the equipment; it cannot be changed
     * @param newName the updated equipment name
     * @param newPower the updated power rating
     * @param newQuantity the updated equipment quantity
     * @param newHours the updated operating hours
     * @return true if the equipment was found and updated, or false if no
     *         equipment with that ID exists
     */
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