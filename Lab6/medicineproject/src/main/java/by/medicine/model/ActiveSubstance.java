package by.medicine.model;

import by.medicine.enums.SubstanceStatus;

public class ActiveSubstance {

    private String name;
    private String description;
    private SubstanceStatus status;

    public ActiveSubstance(String name, String description,
                           SubstanceStatus status) {
        this.name = name;
        this.description = description;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public SubstanceStatus getStatus() {
        return status;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setStatus(SubstanceStatus status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Название: " + name
                + ", описание: " + description
                + ", статус: " + status;
    }
}