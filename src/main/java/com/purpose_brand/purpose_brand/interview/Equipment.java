package com.purpose_brand.purpose_brand.interview;

class Equipment {
    private String id;
    private EquipmentCategory category;
    private EquipmentStatus status;

    public Equipment(String id, EquipmentCategory category, EquipmentStatus status) {
        this.id = id;
        this.category = category;
        this.status = status;
    }


    public String getId() {
        return id;
    }

    public EquipmentCategory getCategory() {
        return category;
    }

    public EquipmentStatus getStatus() {
        return status;
    }

    public void setStatus(EquipmentStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Equipment{id='" + id + "', category=" + category + ", status=" + status + "}";
    }

}
