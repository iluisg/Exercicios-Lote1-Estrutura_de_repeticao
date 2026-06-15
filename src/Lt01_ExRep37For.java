
/**
 *
 * 37. Receba um número inteiro.
 * Calcule e mostre a série de Fibonacci até o seu N’nésimo termo.
 */
import javax.swing.JOptionPane;

public class Lt01_ExRep37For {

    public static void main(String[] args) {
        int n, i, nant = 1, nant2 = 0, nat;

        n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para a análise da série Fibonnacci: "));

        if (n <= 0) {
            System.out.println("Este número é inválido.");
        } else if (n == 1) {
            System.out.println("O 1º termo da série Fibonnacci é " + nant2);
        } else {
            System.out.println("O 1º termo da série Fibonnacci é " + nant2);
            System.out.println("O 2º termo da série Fibonnacci é " + nant);

            if (n > 2) {
                for (i = 3; i <= n; i++) {
                    nat = nant2 + nant;
                    System.out.println("O " + i + "º termo da série Fibonnacci é " + nat);
                    nant2 = nant;
                    nant = nat;
                }
            }
        }
    }
}
