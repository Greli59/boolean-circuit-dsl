package circuits;

import java.io.Serializable;

public abstract class Composant implements Comparable<Composant>, Serializable{

	public abstract boolean getEtat() throws NonConnecteException;

	public String getId() {
		
		return super.toString(); // class@numero renvoye par Object
		
	}

	public String description() {
		return this.getId();
	}

	public String traceEtat() {
		String result = "Description :";
		result += this.description();
		result += "\nEtat :";
		try{
			result += this.getEtat() +"\n";
		} catch(NonConnecteException ex) {
			result += "Composant non connecte\n";
		}
		result +="\n";
		return result;

	}

	public int compareTo(Composant comp){
		return this.getId().compareTo(comp.getId());
	}
}
