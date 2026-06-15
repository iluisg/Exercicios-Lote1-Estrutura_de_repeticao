
/**
 *
 * Receba 100 números inteiros reais. Verifique e mostre o maior e o menor valor. Obs.: somente valores positivos.
 */
import javax.swing.JOptionPane;

public class Lt01_ExRep38FOR {

    public static void main(String args[]) {
        int n, i, menor, maior;
        menor = 0;
        maior = 0;

        for (i = 1; i <= 100; i++) {
            n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número positivo"));
            if (n < 0) {
                System.out.println("Este número não é positivo.");
            }
            else if (i == 0) {
                menor = n;
                maior = n;
            } else {
                if (n <= menor) {
                    menor = n;
                } else if (n >= maior) {
                    maior = n;
                }
            }
        }
        System.out.println("O maior número registrado foi: " + maior);
        System.out.println("O menor número registrado foi: " + menor);
    }

}
