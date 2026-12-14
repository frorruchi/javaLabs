package by.medicine.interfaces;

import by.medicine.enums.SubstanceStatus;
import by.medicine.model.ActiveSubstance;

public interface SubstanceOperations {

    void addSubstance(ActiveSubstance substance);

    void researchSubstance(ActiveSubstance substance);

    void changeStatus(
            ActiveSubstance substance,
            SubstanceStatus status);

    void updateSubstanceInfo(
            ActiveSubstance substance,
            String description);

    String getSubstanceInfo(ActiveSubstance substance);
}