package circuits;

public class Interrupteur extends Composant {

	public String name;

	public Interrupteur(String name){
		this.name = name;
	}

	public Interrupteur(){
		this.name = "NoName";
	}

	protected boolean etat;

	public void on() {

		etat = true;

	}

	public void off() {

		etat = false;

	}

	public boolean getEtat() throws NonConnecteException {

		return etat;

	}

}
