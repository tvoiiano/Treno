import java.util.ArrayList;

public class Treno {
    private ArrayList<Vagone> treno;

    public Treno() {
        this.treno = new ArrayList<>();
    }

    public ArrayList<Vagone> getTreno() {
        return treno;
    }

    public void aggiungiVagone(Vagone v) {
        treno.add(v);
    }

    public void rimuoviVagone(Vagone v) {
        if(treno.contains(v)) {
            treno.remove(v);
        }
    }

    public int calcolaPesoComplessivo() {
        int peso = 0;
        
        for(Vagone x: treno) {
            peso += x.calcolaPeso();
        }

        return peso;
    }

    public String toString() {
        String s = "Codici di ogni vagone del treno: \n";
        int i = 1;

        for(Vagone x: treno) {
            s += i++ + ". " + x.getCodice() + "\n";
        }

        return s;
    }
}
