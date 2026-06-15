/**
 *
 *33. Receba um número. Calcule e mostre a série 1 + 1/2 + 1/3 + ... + 1/N. 
 */
import javax.swing.JOptionPane;

public class Lt01_ExRep33For{
    public static void main (String args[]){
        int n,i;
        double soma=0;
        
        n = Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro."));
                
        for (i=1;i<=n; i++){
            soma+=(1.0/i);
        }
        System.out.println("A soma da série do número "+n+" é "+soma);
    }
    
}
