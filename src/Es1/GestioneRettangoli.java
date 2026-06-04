package Es1;

import Es1.entities.Rettangolo;

public class GestioneRettangoli {
    static void main(String[] args) {
        Rettangolo rettangolo1 = new Rettangolo(17, 4);
        Rettangolo rettangolo2 = new Rettangolo(12.3, 13.6);

        stampaRettangoliSomma(rettangolo1, rettangolo2);
    }

    public static void stampaRettangolo(Rettangolo rettangolo) {
        System.out.println( "Altezza: " + rettangolo.getAltezza() + " - Lunghezza: " + rettangolo.getLunghezza());
        System.out.println("Area del rettangolo: " + rettangolo.calcolaArea());
        System.out.println("Perimetro del rettangolo: " + rettangolo.calcolaPerimetro());
        System.out.println("------");
    }

    public static void stampaRettangoliSomma(Rettangolo rettangolo1, Rettangolo rettangolo2) {
        System.out.println("Primo Rettangolo");
        stampaRettangolo(rettangolo1);
        System.out.println("Secondo Rettangolo");
        stampaRettangolo(rettangolo2);

        double sommaPerimetro = rettangolo1.calcolaPerimetro() + rettangolo2.calcolaPerimetro();
        double sommaArea = rettangolo1.calcolaArea() + rettangolo2.calcolaArea();

        System.out.println("Somma dei perimetri: " + sommaPerimetro);
        System.out.println("Somma delle Aree: " + sommaArea);
    }
}
