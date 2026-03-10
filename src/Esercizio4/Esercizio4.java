package Esercizio4;

public class Esercizio4 {

    public static String countdown(int secondi) {

        if (secondi < 0) {
            secondi = Math.abs(secondi);
        }

        if (secondi > 20) {
            secondi = 20;
        }

        String report = "";

        for (int i = secondi; i >= 1; i--) {

            if (i % 2 == 0) {
                report += "[OK] Secondo " + i + "\n";
            } else {
                report += "[CHECK] Secondo " + i + "\n";
            }

            if (i == 10) {
                report += "--- SEPARAZIONE STADIO ---\n";
            }
        }

        report += "IGNITION";

        return report;
    }

    public static void main(String[] args) {

        System.out.println(countdown(20));

    }
}