package co2_calc;

import java.io.PrintStream;
import java.util.Locale;
import java.util.Scanner;

/* Question and answers over the given streams. */
public class Cli {
    private final Scanner in;
    private final PrintStream out;

    public Cli(Scanner in, PrintStream out) {
        this.in = in;
        this.out = out;
    }

    /* Runs the qna and returns the total kg CO2 per semester. */
    public double run() {
        out.println("=== Student travel CO2 calculator ===");
        double total = 0;
        do {
            total += askTrip();
        } while (yes("Add another trip?"));
        out.printf(Locale.ROOT, "TOTAL per semester: %.2f kg CO2%n", total);
        return total;
    }

    private double askTrip() {
        boolean university = choose("Trip purpose:", "University", "Home country") == 0;
        Leg outward = askLeg();
        Leg back = null;
        if (yes("Round trip?")) {
            back = yes("Same transport and distance on the way back?") ? outward : askLeg();
        }
        int journeys;
        if (university) {
            journeys = EmissionCalc.commuteCount(askInt("Times per day:"),
                    askInt("Days per week:"), askInt("Weeks per semester:"));
        } else {
            journeys = askInt("Journeys home per semester:");
        }
        double kg = EmissionCalc.totalKg(outward, back, journeys);
        out.printf(Locale.ROOT, "This trip: %d journeys, %.2f kg CO2%n", journeys, kg);
        return kg;
    }

    private Leg askLeg() {
        String[] labels = new String[Mode.values().length];
        for (int i = 0; i < labels.length; i++) {
            labels[i] = Mode.values()[i].label();
        }
        Mode mode = Mode.values()[choose("Transport mode:", labels)];
        double grams = mode.gramsPerKm();
        if (mode == Mode.CAR) {
            String[] cars = CarModels.ALL.stream()
                    .map(c -> c.name() + " (" + (int) c.gramsPerKm() + " g/km)")
                    .toArray(String[]::new);
            grams = CarModels.ALL.get(choose("Car model:", cars)).gramsPerKm();
        }
        out.println("One-way distance in km:");
        return new Leg(mode, Double.parseDouble(in.next()), grams);
    }

    private int choose(String question, String... options) {
        out.println(question);
        for (int i = 0; i < options.length; i++) {
            out.println("  " + (i + 1) + ") " + options[i]);
        }
        return Integer.parseInt(in.next()) - 1;
    }

    private int askInt(String question) {
        out.println(question);
        return Integer.parseInt(in.next());
    }

    private boolean yes(String question) {
        out.println(question + " (y/n)");
        return in.next().equalsIgnoreCase("y");
    }
}
