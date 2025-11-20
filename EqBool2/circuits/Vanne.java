package circuits;

public class Vanne extends Composant {

	public String name;

	public Vanne(String name){
		this.name = name;
	}

	public Vanne(){
		this.name = "NoName";
	}
	
	public boolean getEtat() throws NonConnecteException {

		if (in == null) {

			throw new NonConnecteException();

		} else {

			return in.getEtat();

		}
	}

	protected Composant in;
	
	public void setIn(Composant comp) {
		
		in = comp;
		
	}

	public String description() {

		String result = getId() + " in: ";
		if (in != null) result += in.getId();
		else result += "non connecté ";

		return result;
	}
}
