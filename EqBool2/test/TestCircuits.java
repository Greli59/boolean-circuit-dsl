package test;

import java.util.*;
import circuits.*;
import java.util.Scanner;

public class TestCircuits {

	public static void printIds(Composant[] composants){
		for (Composant comp : composants){
			System.out.println(comp.getId());
		}
	}

	public static void descriptions(Composant[] composants){
		for (Composant comp : composants){
			System.out.println(comp.description());
		}
	}

	/*
	public static void traceEtats(Composant[] composants) {
		for (Composant comp : composants){
			System.out.println("Description :");
			System.out.println(comp.description());
			System.out.println("Etat :");
			try{
				System.out.println(comp.getEtat() + "\n");
			} catch(NonConnecteException ex) {
				System.out.println("Composant non connecte");
			}
		}
	}*/

	public static String traceEtats(Composant[] composants) {
		String result = "";
		for (Composant comp : composants){
			result += comp.traceEtat();
		}
		return result;
	}

	public static void test(Circuit circ) {
		System.out.println("DEBUT DU TEST");
        List<String> nomenclature = circ.nomenclature();
        System.out.println("Nomenclature:");
        System.out.println(nomenclature);
		System.out.println();

        System.out.println("Description:");
        circ.description();
		System.out.println();


		System.out.println("Ins:");
		List<Interrupteur> ins = circ.getIns();
		for (Interrupteur in : ins){
			System.out.println(in.getId());
		}
		System.out.println();

		System.out.println("Outs:");
		List<Vanne> outs = circ.getOuts();
		for (Vanne out : outs){
			System.out.println(out.getId());
		}
		System.out.println();

		System.out.println("Interrupteur=>true:");
		for (Interrupteur interrupteur : ins) {
            interrupteur.on();
        }


		System.out.println("\u001B[31m"+"État avant le sondage:"+"\u001B[0m");
		circ.traceEtats();

		// Test probe

		System.out.println("\u001B[31m"+"Probe:"+"\u001B[0m");
		circ.probe();
		System.out.println("Apres Probe:");
		circ.traceEtats();

		// Test resetSondes
		System.out.println("\u001B[31m"+"Reset des sondes:"+"\u001B[0m");
		circ.resetSondes();
		System.out.println("Apres reset des sondes:");
		circ.traceEtats();

		// Test unProbe
		System.out.println("\u001B[31m"+"Unprobe"+"\u001B[0m");
		circ.unProbe();
		System.out.println("Apres unprobe");
		circ.traceEtats();

		System.out.println("FIN DU TEST");
    }



	public static void main(String[] args){
		//Construction

		Composant composants[] = new Composant[7];


		composants[0] = new Interrupteur();
		composants[1] = new Interrupteur();
		composants[2] = new Interrupteur();
		composants[3] = new Or();
		composants[4] = new Not();
		composants[5] = new And();
		composants[6] = new Vanne();

		((Or)composants[3]).setIn1(composants[0]);
		((Or)composants[3]).setIn2(composants[1]);

		((Not)composants[4]).setIn(composants[2]);

		((And)composants[5]).setIn1(composants[3]);
		((And)composants[5]).setIn2(composants[4]);

		((Vanne)composants[6]).setIn(composants[5]);

		//Connexions


		/*// v1
		Or o = new Or();
		o.setIn1(composants[0]);
		o.setIn2(composants[1]);
		composants[3] = o;
		*/

		// v2
		/*
		((Porte2Entrees)composants[3]).setIn1(composants[0]);
		//((Or)composants[3]).setIn1(new LazySonde(composants[3],"in1"));
		((Porte2Entrees)composants[3]).setIn2(composants[1]);


		((Porte2Entrees)composants[5]).setIn1(composants[3]);
		((Porte2Entrees)composants[5]).setIn2(composants[4]);
		*/




        Circuit circ= new Circuit("Circuit Exemple", composants);
		//circ.composants.add(new And());
        test(circ);

		Scanner scanner = new Scanner(System.in);
		System.out.print("Entrez le nom du fichier à sauvegarder: ");
		String fileName = scanner.nextLine();

		try{circ.save(fileName);
		}  catch (Exception e) {}
		System.out.println("Circuit sauvegardé");

		//Affichage

		//printIds(composants);


		/*
		try{
		traceEtats(composants);
		}
		catch(NonConnecteException ex){
			System.out.println("Au moins un composant non connecte");
		}
		*/
		//System.out.println(traceEtats(composants));

		//System.out.println(composants[3].description());
		//System.out.println(composants[5].description());
		//descriptions(composants);
		System.out.println("Au revoir!");
	}
}
