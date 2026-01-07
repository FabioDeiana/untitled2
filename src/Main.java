import java.util.Scanner;

public class Main {

    // ========== ESERCIZIO 1 - if-else if ==========

    // Metodo che controlla se una stringa ha un numero pari o dispari di caratteri
    public static boolean stringaPariDispari(String testo) {
        int lunghezza = testo.length();
        return lunghezza % 2 == 0; // true se pari, false se dispari
    }

    // Metodo che controlla se un anno è bisestile
    public static boolean annoBisestile(int anno) {
        // Un anno è bisestile se:
        // - è divisibile per 4
        // - se è divisibile per 100 deve essere anche divisibile per 400
        if (anno % 4 == 0) {
            if (anno % 100 == 0) {
                return anno % 400 == 0;
            }
            return true;
        }
        return false;
    }

    public static void esercizio1() {
        Scanner scanner = new Scanner(System.in);

        // Test metodo stringaPariDispari
        System.out.println("=== Test stringaPariDispari ===");
        System.out.print("Inserisci una stringa: ");
        String stringa = scanner.nextLine();

        if (stringaPariDispari(stringa)) {
            System.out.println("La stringa ha un numero PARI di caratteri (" + stringa.length() + ")");
        } else {
            System.out.println("La stringa ha un numero DISPARI di caratteri (" + stringa.length() + ")");
        }

        // Test metodo annoBisestile
        System.out.println("\n=== Test annoBisestile ===");
        System.out.print("Inserisci un anno: ");
        int anno = scanner.nextInt();

        if (annoBisestile(anno)) {
            System.out.println(anno + " è un anno BISESTILE");
        } else {
            System.out.println(anno + " NON è un anno bisestile");
        }
    }

    // ========== ESERCIZIO 2 - switch ==========

    public static void esercizio2() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Conversione Numero in Lettera ===");
        System.out.print("Inserisci un numero intero: ");
        int numero = scanner.nextInt();

        switch (numero) {
            case 0:
                System.out.println("zero");
                break;
            case 1:
                System.out.println("uno");
                break;
            case 2:
                System.out.println("due");
                break;
            case 3:
                System.out.println("tre");
                break;
            default:
                System.out.println("ERRORE: Il numero deve essere compreso tra 0 e 3");
                break;
        }
    }

    // ========== ESERCIZIO 3 - while ==========

    public static void esercizio3() {
        Scanner scanner = new Scanner(System.in);
        String input = "";

        System.out.println("=== Suddivisione Stringa in Caratteri ===");
        System.out.println("Inserisci una stringa per visualizzarla carattere per carattere");
        System.out.println("Inserisci ':q' per uscire dal programma\n");

        // Il ciclo continua finché l'utente non inserisce ":q"
        while (!input.equals(":q")) {
            System.out.print("Inserisci una stringa: ");
            input = scanner.nextLine();

            // Controlla se l'utente vuole uscire
            if (input.equals(":q")) {
                System.out.println("Uscita dal programma...");
                break;
            }

            // Suddivide la stringa in caratteri separati da virgola
            System.out.print("Caratteri separati: ");
            for (int i = 0; i < input.length(); i++) {
                System.out.print(input.charAt(i));
                if (i < input.length() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("\n");
        }
    }

    // ========== ESERCIZIO 4 - for ==========

    public static void esercizio4() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Conto alla Rovescia ===");
        System.out.print("Inserisci un numero intero: ");
        int numero = scanner.nextInt();

        System.out.println("\nConto alla rovescia da " + numero + " a 0:");

        // Ciclo for che parte dal numero inserito e conta alla rovescia fino a 0
        for (int i = numero; i >= 0; i--) {
            System.out.println(i);
        }

        System.out.println("\nConto alla rovescia completato!");
    }

    // ========== MAIN ==========

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continua = true;

        while (continua) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("MENU ESERCIZI - Strutture di Controllo Java");
            System.out.println("=".repeat(50));
            System.out.println("1. Esercizio 1 - if-else if (stringaPariDispari + annoBisestile)");
            System.out.println("2. Esercizio 2 - switch (numero in lettera)");
            System.out.println("3. Esercizio 3 - while (suddivisione stringa)");
            System.out.println("4. Esercizio 4 - for (conto alla rovescia)");
            System.out.println("0. Esci");
            System.out.println("=".repeat(50));
            System.out.print("Scegli un esercizio: ");

            int scelta = scanner.nextInt();
            scanner.nextLine(); // Consuma il newline

            System.out.println();

            switch (scelta) {
                case 1:
                    esercizio1();
                    break;
                case 2:
                    esercizio2();
                    break;
                case 3:
                    esercizio3();
                    break;
                case 4:
                    esercizio4();
                    break;
                case 0:
                    System.out.println("Arrivederci!");
                    continua = false;
                    break;
                default:
                    System.out.println("Scelta non valida!");
            }
        }

        scanner.close();
    }
}