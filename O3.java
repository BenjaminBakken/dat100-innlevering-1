import java.util.Scanner;

public class O3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        int tall;

        do {

            System.out.print("Skriv in et heltall: ");
            tall = input.nextInt();

        } while (tall < 0);

        System.out.println(tall + "! = " + fakultet(tall));

        input.close();
    }

    // Metode for å regne ut fakultet ved hjelp av rekursjon.
    public static long fakultet(int n) {

        if (n == 0) {
            return 1;
        } else {
            return n * fakultet(n-1);
        }
    }
}
