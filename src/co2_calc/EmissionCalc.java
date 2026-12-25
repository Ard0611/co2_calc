package co2_calc;

public final class EmissionCalc {
    private EmissionCalc() { }

    /* kg CO2 for travelling one leg once. */
    public static double legKg(Leg leg) {
        return leg.km() * leg.gramsPerKm() / 1000.0;
    }

    /* Journeys per semester for a regular commute. */
    public static int commuteCount(int perDay, int daysPerWeek, int weeks) {
        return perDay * daysPerWeek * weeks;
    }

    /* kg CO2 per semester; back is null for a one-way journey. */
    public static double totalKg(Leg out, Leg back, int journeys) {
        double once = legKg(out);
        if (back != null) {
            once += legKg(back);
        }
        return once * journeys;
    }
}
