
/**
 *
36.Receba um número N. Calcule e mostre a série 1 + 1/1! + 1/2! + ... + 1/N! 
 */
import javax.swing.JOptionPane;

public class Lt01_ExRep36For{
    public static void main (String args[]){
        double n, fat=1,i,serie=1;
        
        n=Double.parseDouble(JOptionPane.showInputDialog("Digite um número inteiro: "));
        
        for (n=n;n>=1;n--){
            i=n;
            fat=1;
            for (i=i;i>=1;i--){
                fat*=i;
            }
            serie+=(1/fat);    
        }
        System.out.println("O valor da série é "+serie);
    }
    
}
