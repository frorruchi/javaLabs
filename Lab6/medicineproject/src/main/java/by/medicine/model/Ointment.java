package by.medicine.model;

public class Ointment extends Medicine {

    private String baseType;
    private String applicationType;

    public Ointment(String name, String manufacturer,
                    String baseType, String applicationType) {

        super(name, manufacturer);

        this.baseType = baseType;
        this.applicationType = applicationType;
    }

    public void showApplicationInfo() {
        System.out.println("Тип основы: " + baseType);
        System.out.println("Способ применения: "
                + applicationType);
    }

    @Override
    public double calculateDosage() {
        // Условный учебный показатель, не медицинская доза.
        return 1.0;
    }

    @Override
    public void printInformation() {
        super.printInformation();
        System.out.println("Тип препарата: мазь");
        showApplicationInfo();
    }
}