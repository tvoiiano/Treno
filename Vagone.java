public abstract class Vagone {
    protected String codice;
    protected int pesoAVuoto;
    protected String azienda;
    protected String anno;

    public Vagone(String codice, int pesoAVuoto, String azienda, String anno) {
        this.codice = codice;
        this.pesoAVuoto = pesoAVuoto;
        this.azienda = azienda;
        this.anno = anno;
    }

    public String getCodice() {
        return codice;
    }

    public void setCodice(String codice) {
        this.codice = codice;
    }

    public int getPesoAVuoto() {
        return pesoAVuoto;
    }

    public void setPesoAVuoto(int pesoAVuoto) {
        this.pesoAVuoto = pesoAVuoto;
    }

    public String getAzienda() {
        return azienda;
    }

    public void setAzienda(String azienda) {
        this.azienda = azienda;
    }

    public String getAnno() {
        return anno;
    }

    public void setAnno(String anno) {
        this.anno = anno;
    }

    public abstract int calcolaPeso();

    public String toString() {
        String s = "";

        s = "Codice del vagone: " + codice + "\nPeso a vuoto: " + 
            pesoAVuoto + "\nAzienda costruttrice: " + azienda + 
            "\nAnno di costruzione: " + anno + "\n";

        return s;
    }
}