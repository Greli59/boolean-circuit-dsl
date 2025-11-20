package circuits;


public class Not extends Porte {
	
	public boolean getEtat() throws NonConnecteException {
		if (in == null) {
			throw new NonConnecteException();
		} else {
			return !in.getEtat();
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

	public void probe(SondesTable tableSondes){
		if (in instanceof Interrupteur){
			LazySonde sonde = tableSondes.getSonde((Interrupteur)in, this, "in");
			setIn(sonde);
		}
	}
	
	public void unProbe(SondesTable tableSondes) {
		if (in instanceof LazySonde) {
			Interrupteur interrupteur = tableSondes.getInterrupteur((LazySonde)in);
			if (interrupteur != null) {
				setIn(interrupteur);
			}
		}
	}
}
