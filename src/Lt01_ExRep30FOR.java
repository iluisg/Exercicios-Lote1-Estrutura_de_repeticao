/**
Receba a data de nascimento e atual em ano, mês e dia. 
Calcule e mostre a idade em anos, meses e dias, considerando os anos bissextos. 
 */

import javax.swing.JOptionPane;

public class Lt01_ExRep30FOR {
    public static void main (String args[]){
            int diasnomes=0,diacont, mescont, anocont;
            int dianasc, mesnasc, anonasc, diaatual,mesatual,anoatual;
            int idadedia=0,idademes=0,idadeano=0;
            
            dianasc=Integer.parseInt(JOptionPane.showInputDialog("Digite o dia de nascimento: "));
            mesnasc=Integer.parseInt(JOptionPane.showInputDialog("Digite o mes de nascimento: "));
            anonasc=Integer.parseInt(JOptionPane.showInputDialog("Digite o mes de nascimento: "));
            
            diaatual=Integer.parseInt(JOptionPane.showInputDialog("Digite o dia de hoje: "));
            mesatual=Integer.parseInt(JOptionPane.showInputDialog("Digite o mês atual: "));
            anoatual=Integer.parseInt(JOptionPane.showInputDialog("Digite o ano atual: "));
            
            diacont=dianasc;
            mescont=mesnasc;
            anocont=anonasc;
            
            while ((diacont != diaatual) || (mescont != mesatual) || (anocont != anoatual)) {
                // 1. Primeiro descobre quantos dias tem o mês que estamos contando
                switch(mescont){
                    case 1: case 3: case 5: case 7: case 8: case 10: case 12: 
                        diasnomes = 31; 
                        break;
                    case 4: case 6: case 9: case 11: 
                        diasnomes = 30; 
                        break;
                    case 2:
                        if ((anocont % 4 == 0 && anocont % 100 != 0) || (anocont % 400 == 0)) 
                            diasnomes = 29;
                        else 
                            diasnomes = 28;
                        break;
                }

                // 2. Incrementa os contadores
                diacont++;
                idadedia++;

                // 3. Verifica se virou o mês ANTES de continuar
                if (diacont > diasnomes) {
                    diacont = 1;
                    mescont++;
                    idadedia = 0; // Se virou o mês, a idade em dias "restantes" é zero
                    idademes++;
                }

                // 4. Verifica se virou o ano
                if (mescont > 12){
                    mescont = 1;
                    anocont++;
                    idademes = 0;
                    idadeano++;
                }
            }
                System.out.println("Idade exata: "+idadeano+" anos, "+idademes+" meses e "+idadedia+" dias.");
            }
}
         

    

