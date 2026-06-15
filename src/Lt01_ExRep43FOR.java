
/**
 *
 * 43. Calcule e mostre quantos anos serão necessários para que Ana seja maior que Maria
 * sabendo que Ana tem 1,10 m e cresce 3 cm ao ano e Maria tem 1,5 m e cresce 2 cm ao ano.
 */
public class Lt01_ExRep43FOR {

    public static void main(String args[]) {
        int ana, maria, anos;

        maria = 150;
        anos = 0;

        for (ana = 110; ana <= maria; ana += 3) {
            maria+=2;
            anos++;
        }
        System.out.println("A altura de Ana ultrapassará a de Maria em " + anos + " anos.");
    }

}
