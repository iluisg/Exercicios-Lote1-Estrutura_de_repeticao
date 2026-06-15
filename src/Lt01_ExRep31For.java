
/**
 *
31.Calcule e mostre o quadrado dos números entre 10 e 150. 
 */

public class Lt01_ExRep31For {
    public static void main (String args []){
        int n,quadrado;
        
        for (n = 10; n <=150;n++){
            quadrado= (int) Math.pow(n,2);
            System.out.println(" O quadrado do número " +n+ " é "+quadrado);          
        }
    }
    
}
