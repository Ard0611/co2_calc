package co2_calc;

import java.util.List;

/** WLTP combined CO2 (g/km) of different car models. */
public final class CarModels {
    public record Car(String name, double gramsPerKm) { }

    public static final List<Car> ALL = List.of(
        new Car("VW Golf", 123), new Car("VW Polo", 129), new Car("VW Tiguan", 144),
        new Car("VW Touran", 159), new Car("Skoda Octavia", 139), new Car("Skoda Kamiq", 132),
        new Car("Opel Corsa", 120), new Car("Audi A3", 126), new Car("Seat Leon", 124),
        new Car("Ford Puma", 128), new Car("Toyota Yaris", 91));

    private CarModels() { }
}
