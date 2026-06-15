/**
 34.Receba um número. Calcule e mostre os resultados da tabuada desse número. 
 */

import javax.swing.JOptionPane;

public class Lt01_ExRep34For{
    public static void main(String args[]){
        int n,i,tab;
        
        n=Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
        
        System.out.println("A tabuada de "+n+" é a seguinte: ");
        for (i=0;i<=10;i++){
            tab=n*i;
            System.out.println(n+" * "+i+" = "+tab);
        }
    }
}
