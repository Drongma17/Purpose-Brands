package com.purpose_brand.purpose_brand.interview;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Location {
        private String id;
        private String name;
        private List<Equipment> listEquipments;

        public Location(String id, String name) {
            this.id = id;
            this.name = name;
            this.listEquipments = new ArrayList<>();
        }

        // Add equipment to this location
        public void addEquipment(Equipment equipment) {
            listEquipments.add(equipment);
        }

        // Remove equipment from this location
        public boolean removeEquipment(Equipment equipment) {
            return listEquipments.remove(equipment);
        }

        // Getters
        public String getId() {
            return id;
        }

        public String getName() {
            return name;
        }

        public List<Equipment> getListEquipments() {
            return Collections.unmodifiableList(listEquipments);
        }

        @Override
        public String toString() {
            return "Location{id='" + id + "', name='" + name + "', equipments=" + listEquipments + "}";
        }
    }