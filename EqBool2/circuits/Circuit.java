package circuits;

import java.util.List;
import java.util.Arrays;
import java.util.Collections;
import java.util.ArrayList;
import java.io.*;

public class Circuit {

    protected String nom;
    protected List<Composant> composants;
    protected SondesTable tableSondes;

    public Circuit(String nom, Composant[] cps){
        this.nom = nom;
        this.composants = new ArrayList<>();
        this.composants.addAll(Arrays.asList(cps));
        Collections.sort(this.composants);
        this.tableSondes = new SondesTable();

    }

    public Circuit() {
        this.nom = "Nom par défaut";
        this.composants = new ArrayList<>();
        this.tableSondes = new SondesTable();
    }

    public void addComposant(Composant comp){
        this.composants.add(comp);
    }

    public String getName() {
        return nom;
    }

    public void setName(String nom) {
        this.nom = nom;
    }


    public List<String> nomenclature() {
        List<String> IDs = new ArrayList<String>();
        for (int i = 0; i < composants.size(); i++) {
            IDs.add(composants.get(i).getId());
        }
        return IDs;
    }



    public void description(){
        System.out.println("Circuit: " + nom + "\n");
        for (int i = 0; i < composants.size(); i++) {
            System.out.println(composants.get(i).description());
        }
    }

    public String descriptionStr() {
        String desc = "Circuit: " + nom + "\n";
        for (Composant comp : composants) {
            desc += comp.description() + "\n";
        }
        return desc;
    }

    public void traceEtats(){
        System.out.println("circuit :" + nom + "\n");
        for (int i = 0; i < composants.size(); i++) {
            System.out.println(composants.get(i).traceEtat());
        }
    }

    public List<Interrupteur> getIns(){
        List<Interrupteur> ins = new ArrayList<Interrupteur>();
        for (int i = 0; i < composants.size(); i++) {
            if (composants.get(i) instanceof Interrupteur)
                ins.add((Interrupteur)composants.get(i));
        }

        return ins;
    }

    public List<Vanne> getOuts(){
        List<Vanne> outs = new ArrayList<Vanne>();
        for (int i = 0; i < composants.size(); i++) {
            if (composants.get(i) instanceof Vanne)
                outs.add((Vanne)composants.get(i));
        }

        return outs;
    }


    public void probe(){
        for (Composant comp : composants){
            if (comp instanceof Porte){
                ((Porte)comp).probe(tableSondes);
            }
        }
    }

    public void resetSondes(){
        tableSondes.resetSondes();
    }

    public void unProbe(){
        for (Composant comp : composants){
            if (comp instanceof Porte){
                ((Porte)comp).unProbe(tableSondes);
            }
        }
    }


    public void save(String fileName) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(fileName))) {
            out.writeObject(nom);
            out.writeObject(composants);
        } catch (IOException e) {
            throw e;
        }
    }

    public void load(String fileName) throws IOException, ClassNotFoundException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(fileName))) {
            nom = (String) in.readObject();
            composants = (List<Composant>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw e;
        }
    }




}
