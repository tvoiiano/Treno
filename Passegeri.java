public class Passegeri extends Vagone{
    private String classe;
    private int postiDisponibili;
    private int postiOccupati;
    private int pesoOccupante = 65;

    public Passegeri(String codice, int pesoAVuoto, String azienda, String anno, String classe, int postiDisponibili, int postiOccupati) {
        super(codice, pesoAVuoto, azienda, anno);
        this.classe = classe;
        this.postiDisponibili = postiDisponibili;
        this.postiOccupati = postiOccupati;
    }

    public Passegeri(String codice, int pesoAVuoto, String azienda, String anno, String classe, int postiDisponibili, int postiOccupati, int pesoOccupante) {
        super(codice, pesoAVuoto, azienda, anno);
        this.classe = classe;
        this.postiDisponibili = postiDisponibili;
        this.postiOccupati = postiOccupati;
        this.pesoOccupante = pesoOccupante;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public int getPostiDisponibili() {
        return postiDisponibili;
    }

    public void setPostiDisponibili(int postiDisponibili) {
        this.postiDisponibili = postiDisponibili;
    }

    public int getPostiOccupati() {
        return postiOccupati;
    }

    public void setPostiOccupati(int postiOccupati) {
        this.postiOccupati = postiOccupati;
    }

    @Override
    public int calcolaPeso() {
        int peso = pesoOccupante * postiOccupati + pesoAVuoto;

        return peso;
    }

    public String toString() {
        String s = super.toString();

        s += "Classe: " + classe + "\nPosti disponibili: " + postiDisponibili + "\nPosti occupati: " + postiOccupati + "\n";

        return s;
    }
}
