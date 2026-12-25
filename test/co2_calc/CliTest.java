package co2_calc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;
import org.junit.jupiter.api.Test;

class CliTest {
    private final ByteArrayOutputStream bytes = new ByteArrayOutputStream();

    private double run(String input) {
        return new Cli(new Scanner(input), new PrintStream(bytes)).run();
    }

    @Test void carCommuteRoundTrip() {
        // university, car, Golf, 10 km, round trip, same back, 1 x 5 x 10
        assertEquals(123.0, run("1 3 1 10 y y 1 5 10 n"), 1e-9);
        String text = bytes.toString();
        assertTrue(text.contains("1) University"));
        assertTrue(text.contains("VW Golf (123 g/km)"));
        assertTrue(text.contains("This trip: 50 journeys, 123.00 kg CO2"));
        assertTrue(text.contains("TOTAL per semester: 123.00 kg CO2"));
    }

    @Test void twoTripsAreAdded() {
        // home by plane one way (290 kg), then home: train out, bus back
        double kg = run("2 8 1000 n 1 y 2 7 100 y n 5 100 2 n");
        assertEquals(290 + 2 * (2.6 + 3.0), kg, 1e-9);
    }
}
