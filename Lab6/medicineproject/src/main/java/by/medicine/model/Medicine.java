package by.medicine.model;

import java.util.ArrayList;
import java.util.List;

import by.medicine.enums.SubstanceStatus;
import by.medicine.interfaces.MedicationOperations;
import by.medicine.interfaces.SubstanceOperations;

public class Medicine implements SubstanceOperations,
                                  MedicationOperations {

    protected String name;
    protected String manufacturer;

    protected List<ActiveSubstance> substances =
            new ArrayList<>();

    public Medicine(String name, String manufacturer) {
        this.name = name;
        this.manufacturer = manufacturer;
    }

    @Override
    public void addSubstance(ActiveSubstance substance) {
        substances.add(substance);
        System.out.println("Добавлено вещество: "
                + substance.getName());
    }

    @Override
    public void researchSubstance(ActiveSubstance substance) {
        if (substances.contains(substance)) {
            System.out.println("Информация об исследовании:");
            System.out.println("Вещество: " + substance.getName());
            System.out.println("Описание: "
                    + substance.getDescription());
            System.out.println("Статус: "
                    + substance.getStatus());
        }
    }

    @Override
    public void changeStatus(
            ActiveSubstance substance,
            SubstanceStatus status) {

        if (substances.contains(substance)) {
            substance.setStatus(status);
            System.out.println("Статус изменён: " + status);
        }
    }

    @Override
    public void updateSubstanceInfo(
            ActiveSubstance substance,
            String description) {

        if (substances.contains(substance)) {
            substance.setDescription(description);
        }
    }

    @Override
    public String getSubstanceInfo(ActiveSubstance substance) {
        if (substances.contains(substance)) {
            return substance.toString();
        }

        return "Вещество не найдено";
    }

    @Override
    public double calculateDosage() {
        // Условный демонстрационный результат.
        return 0;
    }

    @Override
    public void printInformation() {
        System.out.println("Препарат: " + name);
        System.out.println("Производитель: " + manufacturer);

        System.out.println("Действующие вещества:");

        for (ActiveSubstance substance : substances) {
            System.out.println(substance);
        }
    }
}