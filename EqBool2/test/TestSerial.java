package test;

import circuits.*;
import java.util.Scanner;

public class TestSerial {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Entrez le nom du fichier à charger: ");
        String fileName = scanner.nextLine();

        Circuit loadedCircuit = new Circuit("Circuit Chargé", new Composant[0]);

        try {
            loadedCircuit.load(fileName);
            System.out.println("Circuit chargé");
            loadedCircuit.traceEtats();
        } catch (Exception e) {}
    }
}
