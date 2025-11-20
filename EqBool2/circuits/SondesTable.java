package circuits;

import java.util.*;

class SondesTable {
	private Map<LazySonde, Interrupteur> sondesToInterrupteurs;
	private Map<Interrupteur, LazySonde> interrupteursToSondes;

	public SondesTable() {
		this.sondesToInterrupteurs = new HashMap<>();
		this.interrupteursToSondes = new HashMap<>();
    }

	public Interrupteur getInterrupteur(LazySonde sonde) {
		return sondesToInterrupteurs.get(sonde);
    }

    public LazySonde getSonde(Interrupteur interrupteur, Composant cible, String entree){
		if (interrupteursToSondes.containsKey(interrupteur)){
			return interrupteursToSondes.get(interrupteur);
		} else {
			LazySonde nouvelleSonde = new LazySonde(cible, entree);
			sondesToInterrupteurs.put(nouvelleSonde, interrupteur);
			interrupteursToSondes.put(interrupteur, nouvelleSonde);
			return nouvelleSonde;
		}

    }

	public void resetSondes() {
		for (LazySonde sonde : sondesToInterrupteurs.keySet()) {
			sonde.reset();
		}
	}

	public void clear() {
		sondesToInterrupteurs.clear();
		interrupteursToSondes.clear();
	}

}
