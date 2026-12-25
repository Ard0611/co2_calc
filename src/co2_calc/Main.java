package co2_calc;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public final class Main {
    private Main() { }

    public static void main(String[] args) {
        new Cli(new Scanner(System.in, StandardCharsets.UTF_8), System.out).run();
    }
}
