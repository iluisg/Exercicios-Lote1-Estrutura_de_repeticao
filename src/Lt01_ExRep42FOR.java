
/**
 *
 * 42.Calcule e mostre a série 1 + 2/3 + 3/5 + ... + 50/99
 */

public class Lt01_ExRep42FOR {

    public static void main(String args[]) {
        double numerador, denominador, serie;

        denominador = 1;
        serie = 0;

        for (numerador = 1; numerador <= 50; numerador++) {
            serie = serie + (numerador / denominador);
            denominador+=2;
        }
        System.out.println("A somatória desta série é " + serie);
    }

}
