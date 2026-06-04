package Es1.entities;

public class Rettangolo {

    private double altezza;
    private double lunghezza;

    public Rettangolo(double altezza, double lunghezza) {
        this.altezza = altezza;
        this.lunghezza = lunghezza;
    }

    public double calcolaPerimetro() {
        return (altezza + lunghezza) * 2;
    }

    public double calcolaArea() {
        return altezza * lunghezza;
    }

    public double getAltezza() {
        return altezza;
    }

    public double getLunghezza() {
        return lunghezza;
    }

    @Override
    public String toString() {
        return "Rettangolo{" +
                "altezza=" + altezza +
                ", lunghezza=" + lunghezza +
                '}';
    }
}