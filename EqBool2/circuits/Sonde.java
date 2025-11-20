package circuits;

import java.util.Scanner;

public class Sonde extends Composant {


    protected Composant composantConnecte;
    protected String entreeConnectee;

    public Sonde(Composant composantConnecte, String entreeConnectee) {
        this.composantConnecte = composantConnecte;
        this.entreeConnectee = entreeConnectee;
    }

    public boolean getEtat(){
        System.out.print(entreeConnectee + " de " + composantConnecte.getId() + ", true or false? ");
        Scanner scan = new Scanner(System.in);
        boolean reponse = scan.nextBoolean();
        return reponse;

    }
}
