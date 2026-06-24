package com.purpose_brand.purpose_brand.interview;

public class MainClass {


    public static void main(String[] args) {
        System.out.println("=== Initializing Gym Equipment and Locations ===\n");

        // 1. Create instances of Equipment
        Equipment eq1 = new Equipment("EQ-101", EquipmentCategory.CARDIO, EquipmentStatus.ACTIVE);
        Equipment eq2 = new Equipment("EQ-202", EquipmentCategory.STRENGTH, EquipmentStatus.MAINTENANCE);
        Equipment eq3 = new Equipment("EQ-303", EquipmentCategory.FUNCTIONAL, EquipmentStatus.ACTIVE);

        // 2. Create a Location
        Location downtownGym = new Location("LOC-01", "Downtown Fitness Center");

        // 3. Add Equipment to the Location
        downtownGym.addEquipment(eq1);
        downtownGym.addEquipment(eq2);
        downtownGym.addEquipment(eq3);

        // 4. Print the location state
        System.out.println("--- Current Location Details ---");
        System.out.println(downtownGym);
        System.out.println();

        // 5. Modify equipment status and demonstrate management
        System.out.println("--- Updating EQ-202 Status to ACTIVE ---");
        eq2.setStatus(EquipmentStatus.ACTIVE);

        System.out.println("--- Removing Retired/Old Equipment (EQ-303) ---");
        downtownGym.removeEquipment(eq3);

        // 6. Print final state to verify updates
        System.out.println("\n--- Final Location Details ---");
        System.out.println(downtownGym);
    }
}



