/**
 *
41.Mostre todas as possibilidades de 2 dados de forma que a soma tenha como resultado 7.
*/


public class Lt01_ExRep41FOR{
    public static void main (String args[]){
        int d1,d2,soma;
        
        System.out.println("A combinação dos dados é a seguinte: ");
        System.out.println("D1 - D2");   
        
        for (d1=1;d1<=6;d1++){
            for(d2=1;d2<=6;d2++){
                soma=d1+d2;
                if (soma==7){
                    System.out.println(d1+ "  -  "+d2);
                }
            }
        }
    }
}
