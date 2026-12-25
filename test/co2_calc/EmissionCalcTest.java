package co2_calc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class EmissionCalcTest {
    private final Leg bus = new Leg(Mode.LOCAL_BUS, 10, 90);
    private final Leg train = new Leg(Mode.LONG_TRAIN, 100, 26);

    @Test void legInKg() { assertEquals(0.9, EmissionCalc.legKg(bus), 1e-9); }
    @Test void commute() { assertEquals(150, EmissionCalc.commuteCount(2, 5, 15)); }
    @Test void oneWay() { assertEquals(2.7, EmissionCalc.totalKg(bus, null, 3), 1e-9); }
    @Test void differentReturn() { assertEquals(7.0, EmissionCalc.totalKg(bus, train, 2), 1e-9); }

    @Test void modeFactors() {
        double[] expected = {0, 0, 0, 90, 30, 44, 26, 290};
        for (Mode m : Mode.values()) {
            assertEquals(expected[m.ordinal()], m.gramsPerKm());
        }
    }

    @Test void atLeastTenCars() {
        org.junit.jupiter.api.Assertions.assertTrue(CarModels.ALL.size() >= 10);
    }
}
