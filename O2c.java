import java.util.Scanner;

public class O2a {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int poengsum;

        for (int i = 1; i <= 10; i++) {

            System.out.print("\nSkriv inn poengsum " + i + ": ");
            poengsum = input.nextInt();

            if (poengsum > 100 || poengsum < 0) {

                System.out.println("Feilmelding: Ugyldig sum.");
                i--;
                continue;
            } else {

                printKarakter(poengsum, i);
            }
        }
        input.close();
    }

    public static void printKarakter(int poengsum, int i) {

        String karakter = "ABCCDEFFFF"; // Samling av karakterer for hvert 10-poengstrinn.
        int karaktergrense = 90;

        /* Iterer 10 poeng av gangen til man når riktig 10-poengstrinn og
           printer ut tilsvarende karakter fra karakter-stringen. */
        for (int j = 0; j < karakter.length(); j++) {

            if (poengsum >= karaktergrense) {

                System.out.println("Karakter " + i + " er: " + karakter.charAt(j));
                break;

            } else {

                karaktergrense = karaktergrense - 10;
            }
        }
    }
}

