package by.medicine;

import by.medicine.enums.SubstanceStatus;
import by.medicine.model.ActiveSubstance;
import by.medicine.model.Ointment;
import by.medicine.model.Solution;
import by.medicine.model.Tablet;

public class Main {

    public static void main(String[] args) {

        // Создание действующих веществ
        ActiveSubstance substance1 = new ActiveSubstance(
                "Вещество А",
                "Демонстрационное описание А",
                SubstanceStatus.PRESCRIPTION
        );

        ActiveSubstance substance2 = new ActiveSubstance(
                "Вещество Б",
                "Демонстрационное описание Б",
                SubstanceStatus.ALLOWED
        );

        // Создание мази
        Ointment ointment = new Ointment(
                "Мазь А",
                "Производитель А",
                "Жировая",
                "Наружное применение"
        );

        // Создание таблетки
        Tablet tablet = new Tablet(
                "Таблетки Б",
                "Производитель Б",
                500,
                20
        );

        // Создание раствора
        Solution solution = new Solution(
                "Раствор В",
                "Производитель В",
                2,
                100
        );

        // Добавление действующих веществ
        ointment.addSubstance(substance1);
        tablet.addSubstance(substance2);
        solution.addSubstance(substance1);

        // Вывод информации
        System.out.println("\n--- МАЗЬ ---");
        ointment.printInformation();

        System.out.println("\n--- ТАБЛЕТКИ ---");
        tablet.printInformation();

        System.out.println("\n--- РАСТВОР ---");
        solution.printInformation();

        // Исследование вещества
        System.out.println("\n--- ИССЛЕДОВАНИЕ ---");
        ointment.researchSubstance(substance1);

        // Изменение статуса
        System.out.println("\n--- ИЗМЕНЕНИЕ СТАТУСА ---");

        ointment.changeStatus(
                substance1,
                SubstanceStatus.PROHIBITED
        );

        // Изменение информации
        ointment.updateSubstanceInfo(
                substance1,
                "Новое демонстрационное описание"
        );

        // Получение информации
        System.out.println("\n--- ИНФОРМАЦИЯ О ВЕЩЕСТВЕ ---");

        System.out.println(
                ointment.getSubstanceInfo(substance1)
        );
    }
}