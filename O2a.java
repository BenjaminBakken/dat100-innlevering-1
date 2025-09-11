import java.util.Scanner;

public class O2a {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Skriv inn poengsum: ");
        int poengsum = input.nextInt();

        if (poengsum > 100 || poengsum < 0) {

            System.out.println("Feilmelding: Ugyldig sum.");
            input.close();
            return;
        }
        printKarakter(poengsum);

        input.close();
    }

    public static void printKarakter(int poengsum) {

        String karakter = "ABCCDEFFFF"; // Samling av karakterer for hvert 10-poengstrinn.
        int karaktergrense = 90;

        /* Iterer 10 poeng av gangen til man når riktig 10-poengstrinn og
           printer ut tilsvarende karakter fra karakter-stringen. */
        for (int i = 0; i < karakter.length(); i++) {

            if (poengsum >= karaktergrense) {

                System.out.println("Karakteren er: " + karakter.charAt(i));
                break;

            } else {

                karaktergrense = karaktergrense - 10;
            }
        }
    }
}
