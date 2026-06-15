/**
 *
 * 44.Receba o número da base e do expoente. Calcule e mostre o valor da potência. 
 */

import javax.swing.JOptionPane;

public class Lt01_ExRep44FOR {

    public static void main(String args[]) {
        int base, expoente, i, potencia;
        base = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor da base: "));
        expoente = Integer.parseInt(JOptionPane.showInputDialog("Digite o valor do expoente: "));

        potencia = 1;

        for (i = 0; i < expoente; i++) {
            potencia *=base;
        }
        System.out.println(base + " ^ " + expoente + " = " + potencia);
    }
}
