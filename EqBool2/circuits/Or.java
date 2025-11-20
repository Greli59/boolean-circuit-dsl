package circuits;

public class Or extends Porte2Entrees {

    /*
	public boolean getEtat() throws NonConnecteException {

        if (in1 == null || in2 == null){
            throw new NonConnecteException();
        } else {
            return (in1.getEtat() || in2.getEtat());
        }

	}
    */

    public boolean eval(boolean i1, boolean i2){
	return i1 || i2;
	}
}
