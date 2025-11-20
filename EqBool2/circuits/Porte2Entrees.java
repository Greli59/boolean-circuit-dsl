package circuits;

abstract class Porte2Entrees extends Porte {

	private Composant in1, in2;

	public void setIn1(Composant comp) {

		in1 = comp;

	}

	public void setIn2(Composant comp) {

		in2 = comp;

	}


	public String description() {

		String result = this.getId() + " in1: ";

		if (in1 != null) result += in1.getId();
		else result += "non connecté ";

		result += " in2: ";
		if (in2 != null) result += in2.getId();
		else result += "non connecté";

		return result;
	}

	public abstract boolean eval(boolean i1, boolean i2);

	public boolean getEtat() throws NonConnecteException {

        if (in1 == null || in2 == null){
            throw new NonConnecteException();
        } else {
            return eval(in1.getEtat(), in2.getEtat());
        }

	}

	public void probe(SondesTable tableSondes) {
		if (in1 instanceof Interrupteur) {
            LazySonde sonde1 = tableSondes.getSonde((Interrupteur)in1, this, "in1");
            setIn1(sonde1);
        }

        if (in2 instanceof Interrupteur) {
            LazySonde sonde2 = tableSondes.getSonde((Interrupteur)in2, this, "in2");
            setIn2(sonde2);
        }
    }

    public void unProbe(SondesTable tableSondes) {
        if (in1 instanceof LazySonde) {
            Interrupteur interrupteur1 = tableSondes.getInterrupteur((LazySonde)in1);
            if (interrupteur1 != null) {
                setIn1(interrupteur1);
            }
        }

        if (in2 instanceof LazySonde) {
            Interrupteur interrupteur2 = tableSondes.getInterrupteur((LazySonde)in2);
            if (interrupteur2 != null) {
                setIn2(interrupteur2);
            }
        }
    }
}
