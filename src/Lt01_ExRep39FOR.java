
/**
 * 39.Calcule a quantidade de grãos contidos em um tabuleiro de xadrez onde:
 * Casa: 	1	2	3	4	...	64
 * Qdte:	1	2	4	8	...	N
 */


public class Lt01_ExRep39FOR {

    public static void main(String args[]) {
        int casa, quantidade, soma;

        soma = 0;
        quantidade = 0;

        for (casa = 1; casa <= 64; casa++) {
            if (casa == 1) {
                quantidade = 1;
                soma = quantidade;
                System.out.println("A quantidade de grãos na casa " + casa + " é " + quantidade);
            } else {
                quantidade*=2 ;
                System.out.println("A quantidade de grãos na casa " + casa + " é " + quantidade);
                soma+= quantidade;
            }
        }
        System.out.println("A quantidade de grãos no tabuleiro é " + soma);
    }
}
