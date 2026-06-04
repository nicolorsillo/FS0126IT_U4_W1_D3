package Es2;

import Es2.entities.Chiamata;
import Es2.entities.Sim;


public class GestioneTelefonia {
    static void main(String[] args) {

        Sim sim1 = new Sim("340-33987654");

        System.out.println("--------");
        System.out.println("Verifica della Sim");
        System.out.println("--------");
        sim1.stampaDettagliSim();

        Chiamata[] registroSim1 = {
                new Chiamata(1, "3336095583"),
                new Chiamata(10, "3405431455"),
                new Chiamata(7, "32565498138"),
                new Chiamata(50, "3402323539"),
                new Chiamata(17, "3118545658"),
        };

        sim1.setListaChiamate(registroSim1);

        System.out.println("--------");
        System.out.println("Verifica della Sim");
        System.out.println("--------");
        sim1.stampaDettagliSim();
    }
}
