
import java.util.ArrayList;
import java.util.List;

public abstract class Vehicle<T extends Human> {
    private final int maxCapacity;
    private final List<T> passengers;

    public Vehicle(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("Місткість має бути більше 0");
        }
        this.maxCapacity = maxCapacity;
        this.passengers = new ArrayList<>();
    }

    public int getMaxCapacity() {
        return maxCapacity;
    }

    public int getOccupiedSeats() {
        return passengers.size();
    }

    public List<T> getPassengers() {
        return new ArrayList<>(passengers);
    }

    public void board(T passenger) {
        if (passengers.size() >= maxCapacity) {
            throw new FullCapacityException("Транспортний засіб заповнений: " + maxCapacity + " місць");
        }
        passengers.add(passenger);
    }

    public void disembark(T passenger) {
        if (!passengers.remove(passenger)) {
            throw new PassengerNotFoundException("Пасажир " + passenger + " не знаходиться в транспортному засобі");
        }
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + " [місць: " + maxCapacity + ", зайнято: " + passengers.size() + "]";
    }
}