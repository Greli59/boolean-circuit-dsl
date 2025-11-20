package circuits;

import java.util.Scanner;


public class LazySonde extends Sonde{

    private boolean etat = false;
    private boolean init = false;


    public LazySonde(Composant composantConnecte, String entreeConnectee) {
        super(composantConnecte, entreeConnectee);
    }

    public boolean getEtat(){

        if (init == false){
            System.out.print(entreeConnectee + " de " + composantConnecte.getId() + ", true or false? ");
            Scanner scan = new Scanner(System.in);
            etat = scan.nextBoolean();
            init = true;
        }
        return etat;

    }

    public void reset(){
        init = false;
    }


}
