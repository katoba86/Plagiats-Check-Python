package org.katowi;

import org.katowi.normalisierung.Normalisierung;
import org.katowi.normalisierung.steps.PowerRemove;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Plagi-Check ===");

        String code1 = choose(scanner, "Verdachts-Datei");
        String code2 = choose(scanner, "Vergleichs-Datei");

        scanner.close();


        doCheck(code1,code2);


    }

    private static void doCheck(String code1,String code2){


        Normalisierung n = new Normalisierung();

        n.setCode(code1);
        String reducedOriginal = n.loop();
        n.setCode(code2);
        String reducedFaked = n.loop();

        n.addStep(new PowerRemove());
        n.setCode(code1);
        String reducedOriginalPower = n.loop();
        n.setCode(code2);
        String reducedFakedPower = n.loop();

        int levenOriginal = Levenshtein.run(code1,code2);
        int levenCleaned = Levenshtein.run(reducedOriginal,reducedFaked);
        int levenPower = Levenshtein.run(reducedOriginalPower,reducedFakedPower);


        double plagiat = plagiCheck(code1.length(),code2.length(),levenOriginal,levenCleaned,levenPower);

        printErgebnisTabelle(
                code1.length(),
                code2.length(),
                levenOriginal,
                levenCleaned,
                levenPower,
                plagiat


        );
    }

    public static double plagiCheck(int l1, int l2, int levenOriginal, int levenCleaned, int levenPower) {

        if (levenOriginal == 0 || levenCleaned == 0 || levenPower == 0) {
            return 100.0;
        }


        int maxLength = Math.max(l1, l2);
        if (maxLength == 0) return 0.0; //<- gegen nix ist gar nichts ein Plagiat



        double pOhne      = (1.0 - ((double) levenOriginal / maxLength)) * 100.0;
        double pCleaned = (1.0 - ((double) levenCleaned / maxLength)) * 100.0;
        double pPower = (1.0 - ((double) levenPower / maxLength)) * 100.0;

        // Müssen 1 ergeben!
        double gewichtOhne = 0.40;
        double gewichtCleaned = 0.40;
        double gewichtPower = 0.20;


        return (pOhne * gewichtOhne)
                + (pCleaned * gewichtCleaned)
                + (pPower * gewichtPower);


    }

    private static void printErgebnisTabelle(int l1, int l2, int leven1, int leven2,int leven3, double plagiat) {



        System.out.println("==========================================================");
        System.out.println("                    ERGEBNIS                      ");
        System.out.println("==========================================================");
        System.out.printf("| %-38s | %15s |\n", "Msg", "Wert");
        System.out.println("----------------------------------------------------------");
        System.out.printf("| %-38s | %15d |\n", "Länge der Datei 1 (L1)", l1);
        System.out.printf("| %-38s | %15d |\n", "Länge der Datei 2 (L2)", l2);
        System.out.println("----------------------------------------------------------");
        System.out.printf("| %-38s | %15d |\n", "Levenshtein-Distanz (Ohne)", leven1);
        System.out.printf("| %-38s | %15d |\n", "Levenshtein-Distanz (Bereinigt)", leven2);
        System.out.printf("| %-38s | %15d |\n", "Levenshtein-Distanz (Erweitert)", leven3);

        System.out.println("==========================================================");


        System.out.printf("| %-38s | %14.2f %% |\n", "Plagiats-Verdacht", plagiat);
    }


    private static String choose(Scanner scanner, String label) {
        System.out.println("\n--- Wähle " + label + " ---");
        System.out.println("[1] Vorlage auswählen");
        System.out.println("[2] Pfad eingeben");
        System.out.print("Wahl: ");
        String wahl = scanner.nextLine();

        if (wahl.equals("1")) {
            String[] assets = Loader.getAssetList();
            for (int i = 0; i < assets.length; i++) {
                System.out.println("  [" + (i + 1) + "] " + assets[i]);
            }
            System.out.print("Nummer wählen: ");
            int idx = Integer.parseInt(scanner.nextLine()) - 1;
            return Loader.loadAsset(assets[idx]);
        } else {
            System.out.print("Bitte Pfad eingeben: ");
            String path = scanner.nextLine();
            return Loader.loadFile(path);
        }
    }

}
