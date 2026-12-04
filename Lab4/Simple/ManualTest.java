public class ManualTest {

    public static void main(String[] args) {
        System.out.println("ЗАПУСК ТЕСТІВ \n");

        testBusAnyPassenger();
        testTaxiAnyPassenger();
        testFireTruckOnlyFirefighter();
        testPoliceCarOnlyPoliceman();
        testBoardFullCapacity();
        testDisembarkMissingPassenger();
        testGetCountOfHumans();
        testEmptyRoad();
        testAddNullVehicle();
        testInvalidCapacity();
    }

    private static void assertEquals(String testName, int expected, int actual) {
        if (expected == actual) {
            System.out.println("✅ " + testName + " (очікувано: " + expected + ")");
        } else {
            System.out.println("❌ " + testName + " (очікувано: " + expected + ", отримано: " + actual + ")");
        }
    }

    private static void assertThrows(String testName, Class<? extends Throwable> expectedException, Runnable action) {
        try {
            action.run();
            System.out.println("❌ " + testName + " (виключення не було кинуто)");
        } catch (Throwable e) {
            if (expectedException.isInstance(e)) {
                System.out.println("✅ " + testName + " (кинуто " + e.getClass().getSimpleName() + ")");
            } else {
                System.out.println("❌ " + testName + " (очікували " + expectedException.getSimpleName() + ", отримали " + e.getClass().getSimpleName() + ")");
            }
        }
    }

    private static void testBusAnyPassenger() {
        Bus<Human> bus = new Bus<>(3);
        bus.board(new Passenger("Іван"));
        bus.board(new Firefighter("Петро"));
        bus.board(new Policeman("Олег"));
        assertEquals("Автобус приймає будь-яких пасажирів", 3, bus.getOccupiedSeats());
    }

    private static void testTaxiAnyPassenger() {
        Taxi<Human> taxi = new Taxi<>(4);
        taxi.board(new Passenger("Марія"));
        taxi.board(new Policeman("Андрій"));
        assertEquals("Таксі приймає будь-яких пасажирів", 2, taxi.getOccupiedSeats());
    }

    private static void testFireTruckOnlyFirefighter() {
        FireTruck fireTruck = new FireTruck(2);
        fireTruck.board(new Firefighter("Сергій"));
        assertEquals("Пожежна машина приймає пожежника", 1, fireTruck.getOccupiedSeats());

    }

    private static void testPoliceCarOnlyPoliceman() {
        PoliceCar car = new PoliceCar(2);
        car.board(new Policeman("Олег"));
        assertEquals("Поліцейська машина приймає поліцейського", 1, car.getOccupiedSeats());
    }

    private static void testBoardFullCapacity() {
        PoliceCar car = new PoliceCar(1);
        car.board(new Policeman("Олег"));
        assertThrows("Переповнення викликає виключення", FullCapacityException.class,
                () -> car.board(new Policeman("Андрій")));
    }

    private static void testDisembarkMissingPassenger() {
        Passenger p1 = new Passenger("Іван");
        Passenger p2 = new Passenger("Петро");
        Taxi<Passenger> taxi = new Taxi<>(2);
        taxi.board(p1);
        assertThrows("Висадка відсутнього пасажира", PassengerNotFoundException.class,
                () -> taxi.disembark(p2));
    }

    private static void testGetCountOfHumans() {
        Road road = new Road();
        Bus<Human> bus = new Bus<>(5);
        bus.board(new Passenger("1"));
        bus.board(new Firefighter("2"));
        FireTruck fireTruck = new FireTruck(2);
        fireTruck.board(new Firefighter("3"));
        PoliceCar policeCar = new PoliceCar(2);
        policeCar.board(new Policeman("4"));

        road.addCarToRoad(bus);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);
        assertEquals("Підрахунок людей на дорозі", 4, road.getCountOfHumans());
    }

    private static void testEmptyRoad() {
        Road road = new Road();
        assertEquals("Порожня дорога", 0, road.getCountOfHumans());
    }

    private static void testAddNullVehicle() {
        Road road = new Road();
        assertThrows("Додавання null", IllegalArgumentException.class,
                () -> road.addCarToRoad(null));
    }

    private static void testInvalidCapacity() {
        assertThrows("Місткість 0", IllegalArgumentException.class,
                () -> new Bus<Human>(0));
    }
}
