package by.medicine.model;

public class Tablet extends Medicine {

    private double tabletMass;
    private int tabletsCount;

    public Tablet(String name, String manufacturer,
                  double tabletMass, int tabletsCount) {

        super(name, manufacturer);

        this.tabletMass = tabletMass;
        this.tabletsCount = tabletsCount;
    }

    public void showPackageInfo() {
        System.out.println("Масса одной таблетки: "
                + tabletMass + " мг");

        System.out.println("Количество таблеток: "
                + tabletsCount);
    }

    @Override
    public double calculateDosage() {
        // Условный учебный показатель, не медицинская доза.
        return 1.0;
    }

    @Override
    public void printInformation() {
        super.printInformation();
        System.out.println("Тип препарата: таблетки");
        showPackageInfo();
    }
}