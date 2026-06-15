
/**
 *
 * 40.Receba 2 números inteiros. Verifique e mostre todos os números primos existentes entre eles.
 */
import javax.swing.JOptionPane;

public class Lt01_ExRep40WHILE {

    public static void main(String args[]) {
        int n1, n2, divisor, aux;

        n1 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        n2 = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));

        divisor = 2;

        if (n1 <= 1 || n2 <= 1) {
            System.out.println("O intervalo digitado é inválido, reinicie e digite números maiores que 1.");
        } else if (n1 == n2) {
            System.out.println("Os número digitados são iguais.Digite números diferentes.");
        } else {
            if (n1 > n2) {
                aux = n1;
                n1 = n2;
                n2 = aux;
            }
            while (n1 <= n2) {
                if (n1 % divisor == 0) {
                    if (n1 == divisor) {
                        System.out.println("O número " + n1 + " é primo");
                        n1++;
                        divisor = 2;
                    } else {
                        n1++;
                    }
                } else {
                    divisor++;
                }
            }
        }
    }
}
