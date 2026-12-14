package by.railway.comparator;

import by.railway.model.PassengerCar;
import java.util.Comparator;

public class ComfortComparator implements Comparator<PassengerCar> {

    @Override
    public int compare(PassengerCar first, PassengerCar second) {
        return Integer.compare(
                first.getComfort(),
                second.getComfort()
        );
    }
}