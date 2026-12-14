package by.medicine.model;

public class Solution extends Medicine {

    private double concentration;
    private double volume;

    public Solution(String name, String manufacturer,
                    double concentration, double volume) {

        super(name, manufacturer);

        this.concentration = concentration;
        this.volume = volume;
    }

    public void showSolutionInfo() {
        System.out.println("Концентрация: "
                + concentration + "%");

        System.out.println("Объём: "
                + volume + " мл");
    }

    @Override
    public double calculateDosage() {
        // Условный учебный показатель, не медицинская доза.
        return 1.0;
    }

    @Override
    public void printInformation() {
        super.printInformation();
        System.out.println("Тип препарата: раствор");
        showSolutionInfo();
    }
}