public class Main {
    public static void main(String[] args) {
        Road road = new Road();

        System.out.println(" Створюємо Автобус (10 місць) ");
        Bus<Human> bus = new Bus<>(10);
        bus.board(new Passenger("Іван (звичайний)"));
        bus.board(new Firefighter("Петро (пожежник)"));
        bus.board(new Policeman("Олег (поліцейський)"));
        System.out.println("Автобус поїхав. Зайнято місць: " + bus.getOccupiedSeats() + " з " + bus.getMaxCapacity());

        System.out.println("\n Створюємо Таксі (4 місця) ");
        Taxi<Human> taxi = new Taxi<>(4);
        taxi.board(new Passenger("Марія"));
        taxi.board(new Passenger("Олена"));
        System.out.println("Таксі поїхало. Зайнято місць: " + taxi.getOccupiedSeats() + " з " + taxi.getMaxCapacity());

        System.out.println("\n Створюємо Пожежну машину (6 місць) ");
        FireTruck fireTruck = new FireTruck(6);
        fireTruck.board(new Firefighter("Сергій"));
        fireTruck.board(new Firefighter("Андрій"));
        System.out.println("Пожежна машина готова. Зайнято місць: " + fireTruck.getOccupiedSeats() + " з " + fireTruck.getMaxCapacity());
        System.out.println("[!] Спроба посадити звичайного пасажира в пожежну машину викличе помилку.");

        System.out.println("\n Створюємо Поліцейську машину (4 місця) ");
        PoliceCar policeCar = new PoliceCar(4);
        policeCar.board(new Policeman("Дмитро"));
        System.out.println("Поліцейська машина готова. Зайнято місць: " + policeCar.getOccupiedSeats() + " з " + policeCar.getMaxCapacity());

        System.out.println("\n Виводимо всі машини на дорогу ");
        road.addCarToRoad(bus);
        road.addCarToRoad(taxi);
        road.addCarToRoad(fireTruck);
        road.addCarToRoad(policeCar);

        for (Vehicle<?> car : road.carsInRoad) {
            System.out.println(car);
        }

        System.out.println("Всього людей на дорозі: " + road.getCountOfHumans());

        System.out.println("\n Демонстрація виключень ");
        try {
            System.out.println("Намагаємося посадити ще одного пасажира в поліцейську машину (місця є)...");
            policeCar.board(new Policeman("Максим"));
            System.out.println("Успішно! Зайнято місць: " + policeCar.getOccupiedSeats());
        } catch (FullCapacityException e) {
            System.out.println("Помилка: " + e.getMessage());
        }

        try {
            System.out.println("\nНамагаємося висадити пасажира, якого немає в таксі...");
            taxi.disembark(new Passenger("Невідомий"));
        } catch (PassengerNotFoundException e) {
            System.out.println("Помилка: " + e.getMessage());
        }
    }
}