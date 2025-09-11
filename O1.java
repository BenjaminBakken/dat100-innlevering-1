import java.text.DecimalFormat;
import java.util.Scanner;

public class O1 {

    public static void main(String[] args) {

        /* Variabler for trinnskatt:
           't' er grenseverdiene for å gå til neste trinnskatt-nivå,
           'p' er skattprosentene til tilhørende nivå gjort om til desimaltall.
           'm' er maks skatt for tilsvarende trinn, trinn 5 har ikke maksgrense - derfor ingen m5.
           'ts' er variabler som blir brukt senere for å finne brukers trinnskatt i hvert trinn.*/
        int t1 = 217400, t2 = 306050, t3 = 697150, t4 = 942400, t5 = 1410750;
        double p1 = 0.017, p2 = 0.04, p3 = 0.137, p4 = 0.167, p5 = 0.177;
        double m1 = (t2 - t1) / p1, m2 = (t3 - t2) / p2, m3 = (t4 - t3) / p3, m4 = (t5 - t4) / p4;
        double ts1 = 0, ts2 = 0, ts3 = 0, ts4 = 0, ts5 = 0;

        Scanner input = new Scanner(System.in);

        System.out.print("Skriv inn bruttoinntekt uten desimaler: ");
        int brutto = input.nextInt();

        if (brutto >= t1) {

            ts1 = (brutto - t1) * p1;

        } if (brutto >= t2) {

            ts1 = (t2 - t1) * p1;
            ts2 = (brutto - t2) * p2;

        } if (brutto >= t3) {

            ts2 = (t3 - t2) * p2;
            ts3 = (brutto - t3) * p3;

        } if (brutto >= t4) {

            ts3 = (t4 - t3) * p3;
            ts4 = (brutto - t4) * p4;

        } if (brutto >= t5) {

            ts4 = (t5 - t4) * p4;
            ts5 = (brutto - t5) * p5;
        }

        double totalskatt = ts1 + ts2 + ts3 + ts4 + ts5;

        // Lager et objekt for å formatere utskrift av tall til maks 2 desimaler.
        DecimalFormat formobj = new DecimalFormat("#.##");

        System.out.println("\nDin skatt for hvert skattetrinn:");
        System.out.println("Trinn 1: " + formobj.format(ts1) + " kr");
        System.out.println("Trinn 2: " + formobj.format(ts2) + " kr");
        System.out.println("Trinn 3: " + formobj.format(ts3) + " kr");
        System.out.println("Trinn 4: " + formobj.format(ts4) + " kr");
        System.out.println("Trinn 5: " + formobj.format(ts5) + " kr");
        System.out.println("\nTotalskatten din er: " + formobj.format(totalskatt) + " kr");

        input.close();
    }
}
