package Lista03_gustavolangedonascimento;

import java.util.Scanner;

public class GustavoLangedoNascimentoLista03E08 {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);
        
        double nota01, nota02, nota03, media;
        
        System.out.println("Digite a primeira nota: \n");
        nota01 = scanner.nextDouble();
        
        System.out.println("Digite a segunda nota: \n");
        nota02 = scanner.nextDouble();
        
        System.out.println("Digite a terceira nota: \n");
        nota03 = scanner.nextDouble();
        
        media = (nota01+nota02+nota03)/3;
        
        if (media >= 6) {
            System.out.println("Aprovado");

        } else if (media<6 & media>=3) {
            System.out.println("Em prova final"); 

        } else {
            System.out.println("Reprovado");
        }
    } 
}
