
import java.util.ArrayList;
import java.util.List;

public class Road {
    public List<Vehicle<?>> carsInRoad = new ArrayList<>();

    public int getCountOfHumans() {
        int total = 0;
        for (Vehicle<?> car : carsInRoad) {
            total += car.getOccupiedSeats();
        }
        return total;
    }

    public void addCarToRoad(Vehicle<?> car) {
        if (car == null) {
            throw new IllegalArgumentException("Машина не може бути null");
        }
        carsInRoad.add(car);
    }

    public void clear() {
        carsInRoad.clear();
    }
}