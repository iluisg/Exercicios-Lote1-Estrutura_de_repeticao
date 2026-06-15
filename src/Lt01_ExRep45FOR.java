
/**
 *
 *45. Calcule e mostre a série 1 – 2/4 + 3/9 – 4/16 + 5/25 + ... + 15/225
 */

public class Lt01_ExRep45FOR {

    public static void main(String args[]) {
        double num, den, serie;

        serie = 0;

        for (num = 1; num <= 15; num++) {
            den = Math.pow(num, 2);

            if (num % 2 == 0) {
                serie-= (num / den);
            } else {
                serie+= (num / den);
            }
        }
        System.out.println("O valor da série é " + serie);
    }
}
