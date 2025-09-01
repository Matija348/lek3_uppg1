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

            // Bestäm regler för varje attraktion
            switch (val) {
                case 1: // Cirkuskarusellen
                    kostnad = 2;
                    break;
                case 2: // Berg-och-dalbanan
                    kostnad = 4;
                    kravLangd = 140;
                    System.out.print("Ange din längd (cm): ");
                    int langd = scanner.nextInt();
                    if (langd < kravLangd) {
                        villkorOk = false;
                        System.out.println("Tyvärr! Du måste vara minst " + kravLangd + " cm lång.");
                    }
                    break;
                case 3: // Hästkarusell
                    kostnad = 3;
                    kravAlder = 7;
                    System.out.print("Ange din ålder: ");
                    int alderH = scanner.nextInt();
                    if (alderH < kravAlder) {
                        villkorOk = false;
                        System.out.println("Tyvärr! Du måste vara minst " + kravAlder + " år.");
                    }
                    break;
                case 4: // Spökhuset
                    kostnad = 3;
                    kravAlder = 10;
                    System.out.print("Ange din ålder: ");
                    int alderS = scanner.nextInt();
                    if (alderS < kravAlder) {
                        villkorOk = false;
                        System.out.println("Tyvärr! Du måste vara minst " + kravAlder + " år.");
                    }
                    break;
                default:
                    System.out.println("Ogiltigt val!");
                    villkorOk = false;
            }

             // Om villkor är ok och kuponger räcker
            if (villkorOk) {
                if (kuponger >= kostnad) {
                    kuponger -= kostnad;
                    System.out.println("Du fick åka! -" + kostnad + " kuponger. Kvar: " + kuponger);
                } else {
                    System.out.println("Tyvärr! Du har inte tillräckligt med kuponger.");
                }
            }
        }

        if (kuponger == 0) {
            System.out.println("\nDina kuponger är slut! Tack för att du åkte med oss!");
        }

        scanner.close();
    }
}


