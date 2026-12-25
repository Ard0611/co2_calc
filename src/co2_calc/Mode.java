package co2_calc;

/* Transport modes. Factors: UBA 2024, g CO2e per passenger-km (flight = domestic - just for ease of calculations). */
public enum Mode {
    WALK("Walk", 0), BIKE("Bike", 0), CAR("Car", 0), LOCAL_BUS("Local bus", 90),
    LONG_BUS("Long-distance bus", 30), REGIONAL_TRAIN("Regional train", 44),
    LONG_TRAIN("Long-distance train", 26), PLANE("Plane", 290);

    private final String label;
    private final double gramsPerKm;

    Mode(String label, double gramsPerKm) {
        this.label = label;
        this.gramsPerKm = gramsPerKm;
    }

    public String label() { return label; }

    /* For CAR the value of the chosen car model is used instead from value mentioned in car models... */
    public double gramsPerKm() { return gramsPerKm; }
}
