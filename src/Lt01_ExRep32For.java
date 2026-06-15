

/**
 *
 *Receba um número inteiro. Calcule e mostre o seu fatorial. 
 */
import javax.swing.JOptionPane;

public class Lt01_ExRep32For {
    public static void main(String args[]){
        int n, fat = 1, i;
        
        i = Integer.parseInt(JOptionPane.showInputDialog("Insira um número inteiro: "));

        for (n = i; n > 1; n--){
            fat *= n;
        }
        System.out.println("O fatorial do número " + i + " é " + fat);
    }
}
