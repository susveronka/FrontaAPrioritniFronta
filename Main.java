import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        IFronta fronta = null;

        System.out.println("=== FRONTOVÝ PROGRAM ===");
        System.out.println("Zvol typ fronty:");
        System.out.println("1 - Běžná fronta");
        System.out.println("2 - Prioritní fronta (lichá čísla předbíhají sudá)");

        while (fronta == null) {
            System.out.print("Volba: ");
            String volba = sc.nextLine();
            switch (volba) {
                case "1":
                    fronta = new Fronta();
                    System.out.println("Zvolena běžná fronta.");
                    break;
                case "2":
                    fronta = new PrioritniFronta();
                    System.out.println("Zvolena prioritní fronta.");
                    break;
                default:
                    System.out.println("Neplatná volba, zkus to znovu.");
            }
        }

        // ✳️ Předvyplněná čísla
        int[] cisla = {2, 4, 7, 5, 8, 3, 6};
        System.out.println("\nAutomaticky přidávám čísla do fronty:");
        for (int c : cisla) {
            fronta.vlozit(c);
            System.out.print(c + " ");
        }
        System.out.println("\nHotovo! Aktuální fronta: " + fronta);

        // Hlavní menu
        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Vložit číslo");
            System.out.println("2 - Odebrat číslo");
            System.out.println("3 - Zobrazit frontu");
            System.out.println("4 - Konec");
            System.out.print("Zadej volbu: ");

            String volba = sc.nextLine();

            switch (volba) {
                case "1":
                    System.out.print("Zadej číslo k vložení: ");
                    try {
                        int cislo = Integer.parseInt(sc.nextLine());
                        fronta.vlozit(cislo);
                        System.out.println("Číslo vloženo. Fronta: " + fronta);
                    } catch (NumberFormatException e) {
                        System.out.println("Neplatný vstup!");
                    }
                    break;

                case "2":
                    try {
                        int odebrane = fronta.odebrat();
                        System.out.println("Odebráno: " + odebrane);
                        System.out.println("Fronta: " + fronta);
                    } catch (IllegalStateException e) {
                        System.out.println("Fronta je prázdná!");
                    }
                    break;

                case "3":
                    System.out.println("Aktuální fronta: " + fronta);
                    break;

                case "4":
                    System.out.println("Konec programu.");
                    sc.close();
                    return;

                default:
                    System.out.println("Neplatná volba!");
            }
        }
    }
}
