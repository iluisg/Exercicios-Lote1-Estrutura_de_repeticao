
/**
 *
 35. Receba 2 números inteiros, verifique qual o maior entre eles. 
 Calcule e mostre o resultado da somatória dos números ímpares entre esses valores. 
 */

import javax.swing.JOptionPane;

public class Lt01_ExRep35For{
    public static void main (String args[]){
        int n1,n2,i=0,soma=0,aux=0;
        
        n1=Integer.parseInt(JOptionPane.showInputDialog("Digite um número inteiro: "));
        n2=Integer.parseInt(JOptionPane.showInputDialog("Digite outro número inteiro: "));
        
        if (n1==n2){
            System.out.println("Os números são iguais");
        }else{
            if(n1<n2){
                aux=n2;
                n2=n1;
                n1=aux;
            }
            if(n2%2==0){
                i=n2+1;
            }else{
                i=n2;
            }
            for(i=i;i<=n1;i+=2){
                soma+=i;
            }
            System.out.println("O maior número é " +n1);
            System.out.println("A soma dos números ímpares totaliza "+soma);
        }
    }
}
            
            
        
           