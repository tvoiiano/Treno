public class Merci extends Vagone {
    private double volumeCarico;
    private int pesoMax;
    private int pesoEffetivo;
    
    public Merci(String codice, int pesoAVuoto, String azienda, String anno, double volumeCarico, int pesoMax,
            int pesoEffetivo) {
        super(codice, pesoAVuoto, azienda, anno);
        this.volumeCarico = volumeCarico;
        this.pesoMax = pesoMax;
        this.pesoEffetivo = pesoEffetivo;
    }

    public double getVolumeCarico() {
        return volumeCarico;
    }

    public void setVolumeCarico(double volumeCarico) {
        this.volumeCarico = volumeCarico;
    }

    public int getPesoMax() {
        return pesoMax;
    }

    public void setPesoMax(int pesoMax) {
        this.pesoMax = pesoMax;
    }

    public int getPesoEffetivo() {
        return pesoEffetivo;
    }

    public void setPesoEffetivo(int pesoEffetivo) {
        this.pesoEffetivo = pesoEffetivo;
    }

    public int calcolaPeso() {
        return pesoEffetivo + pesoAVuoto;
    }

    public String toString() {
        String s = super.toString();

        s += "Volume del carico: " + volumeCarico + "\nPeso massimo: " + pesoMax + "\nPeso effetivo: " + pesoEffetivo + "\n";

        return s;
    }
}
