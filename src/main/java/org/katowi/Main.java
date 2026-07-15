package org.katowi;

import org.katowi.normalisierung.Normalisierung;

import java.util.HashMap;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Normalisierung n = new Normalisierung();
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Plagi-Check ===");

        String file1 = choose(scanner, "Verdachts-Datei");
        String file2 = choose(scanner, "Vergleichs-Datei");


        scanner.close();


        //String file1 = Utils.loadAsset("mathe1.py");
        //String file2 = Utils.loadAsset("faked_mathe1.py");


        softMode(file1,file2);
        System.out.println("\n\n");
        powerMode(file1,file2);





    }

    private static void softMode(String file1,String file2){


        System.out.println("Normaler Suchmodus");
        Normalisierung n = new Normalisierung();
        HashMap<String,String> file1Methods = n.loop(file1);
        HashMap<String,String> file2Methods = n.loop(file2);
        PlagiCheck p = new PlagiCheck();
        double[][] res = p.doCompare(file1Methods,file2Methods);
        Utils.printMatrix(res,"f","g");
        System.out.println(p.percentPlagiat(res).toString());
    }


    private static void powerMode(String file1,String file2){
        System.out.println("Harter Vergleich ohne Variablen und Methoden (lediglich Syntax)");
        Normalisierung n = new Normalisierung(true);
        HashMap<String,String> file1Methods = n.loop(file1);
        HashMap<String,String> file2Methods = n.loop(file2);
        PlagiCheck p = new PlagiCheck();
        double[][] res = p.doCompare(file1Methods,file2Methods);
        Utils.printMatrix(res,"f","g");
        System.out.println(p.percentPlagiat(res).toString());
    }



    private static String choose(Scanner scanner, String label) {
        System.out.println("\n--- Wähle " + label + " ---");
        System.out.println("[1] Vorlage auswählen");
        System.out.println("[2] Pfad eingeben");
        System.out.print("Wahl: ");
        String wahl = scanner.nextLine();

        if (wahl.equals("1")) {
            String[] assets = Utils.getAssetList();
            for (int i = 0; i < assets.length; i++) {
                System.out.println("  [" + (i + 1) + "] " + assets[i]);
            }
            System.out.print("Nummer wählen: ");
            int idx = Integer.parseInt(scanner.nextLine()) - 1;
            return Utils.loadAsset(assets[idx]);
        } else {
            System.out.print("Bitte Pfad eingeben: ");
            String path = scanner.nextLine();
            return Utils.loadFile(path);
        }
    }

}
