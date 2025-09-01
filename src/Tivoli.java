import java.util.Scanner;

public class Tivoli {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int kuponger = 10; // Startkapital

        System.out.println("Välkommen till Tivolit! Du har 10 kuponger i ditt åkhäfte.");

        while (kuponger > 0) {
            // Meny för attraktioner
            System.out.println("\nVälj en attraktion:");
            System.out.println("1. Cirkuskarusellen (2 kuponger, inga krav)");
            System.out.println("2. Berg-och-dalbanan (4 kuponger, minst 140 cm)");
            System.out.println("3. Hästkarusell (3 kuponger, minst 7 år)");
            System.out.println("4. Spökhuset (3 kuponger, minst 10 år)");
            System.out.println("5. Avsluta");
            System.out.print("Ditt val: ");
            int val = scanner.nextInt();

             if (val == 5) {
                System.out.println("Tack för besöket! Du hade " + kuponger + " kuponger kvar.");
                break;
            }

            int kravAlder = 0;
            int kravLangd = 0;
            int kostnad = 0;
            boolean villkorOk = true;

